package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Sends one request and turns the answer into a result or a {@link PrawnwireException}. Holds no per-request
 * state, so one instance serves many threads. The API key is only ever put in the {@code Authorization} header.
 */
final class Transport {
  static final ObjectMapper MAPPER =
      new ObjectMapper()
          .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
          .configure(DeserializationFeature.FAIL_ON_TRAILING_TOKENS, true)
          .setVisibility(PropertyAccessor.FIELD, Visibility.NONE)
          .setVisibility(PropertyAccessor.GETTER, Visibility.NONE)
          .setVisibility(PropertyAccessor.IS_GETTER, Visibility.NONE)
          .setVisibility(PropertyAccessor.SETTER, Visibility.NONE);

  static final String VERSION = readVersion();
  static final String USER_AGENT = "prawnwire-java/" + VERSION;

  private static final Pattern DIGITS = Pattern.compile("[0-9]+");
  private static final Pattern FILENAME_STAR = Pattern.compile("filename\\*\\s*=\\s*UTF-8''([^;]+)", Pattern.CASE_INSENSITIVE);
  private static final Pattern FILENAME_QUOTED = Pattern.compile("(?<![*\\w])filename\\s*=\\s*\"([^\"]*)\"", Pattern.CASE_INSENSITIVE);

  /** Turns a decoded answer into a result; it throws when the answer does not have the expected shape. */
  interface Reader<T> {
    T read(JsonNode root) throws IOException;
  }

  private final String apiKey;
  private final String baseUrl;
  private final Duration timeout;
  private final HttpClient http;

  Transport(String apiKey, String baseUrl, Duration timeout, HttpClient http) {
    this.apiKey = apiKey;
    this.baseUrl = baseUrl;
    this.timeout = timeout;
    this.http = http;
  }

  String baseUrl() {
    return baseUrl;
  }

  Duration timeout() {
    return timeout;
  }

  /** Runs a request that answers JSON and reads the result from it. {@code body} and {@code query} may be null. */
  <T> T call(String method, String path, Query query, JsonNode body, Reader<T> reader) {
    return call(method, path, query, body, null, reader);
  }

  /** Like {@link #call(String, String, Query, JsonNode, Reader)}, with headers besides the standard ones. */
  <T> T call(String method, String path, Query query, JsonNode body, Map<String, String> headers, Reader<T> reader) {
    Response response = execute(method, path, query, body, "application/json", headers);
    if (!response.ok()) {
      throw responseError(response);
    }
    JsonNode root;
    try {
      root = MAPPER.readTree(response.body);
    } catch (IOException e) {
      throw invalidResponse(response.status, "The API answered with a body that is not valid JSON.", e);
    }
    if (root == null || root.isMissingNode()) {
      throw invalidResponse(response.status, "The API answered with a body that is not valid JSON.", null);
    }
    try {
      return reader.read(root);
    } catch (IOException e) {
      throw invalidResponse(response.status, "The API answered with a body of an unexpected shape.", e);
    }
  }

  /** Runs a request whose answer is raw bytes. A refusal is still the API's JSON error. */
  AttachmentDownload download(String path) {
    Response response = execute("GET", path, null, null, "*/*", null);
    if (!response.ok()) {
      throw responseError(response);
    }
    return new AttachmentDownload(
        response.body,
        response.header("content-type"),
        filenameFromDisposition(response.header("content-disposition")));
  }

  private Response execute(String method, String path, Query query, JsonNode body, String accept, Map<String, String> headers) {
    String url = baseUrl + path + (query == null || query.toString().isEmpty() ? "" : "?" + query);
    HttpRequest.Builder request =
        HttpRequest.newBuilder(URI.create(url))
            .header("Authorization", "Bearer " + apiKey)
            .header("Accept", accept)
            .header("User-Agent", USER_AGENT);
    if (headers != null) {
      headers.forEach(request::header);
    }
    if (!timeout.isZero()) {
      request.timeout(timeout);
    }
    if (body == null) {
      request.method(method, BodyPublishers.noBody());
    } else {
      request.header("Content-Type", "application/json");
      try {
        request.method(method, BodyPublishers.ofByteArray(MAPPER.writeValueAsBytes(body)));
      } catch (IOException e) {
        throw new IllegalStateException("A JSON tree could not be written", e);
      }
    }

    CompletableFuture<HttpResponse<byte[]>> future = http.sendAsync(request.build(), BodyHandlers.ofByteArray());
    try {
      HttpResponse<byte[]> response =
          timeout.isZero() ? future.get() : future.get(timeout.toMillis(), TimeUnit.MILLISECONDS);
      return new Response(response.statusCode(), response.headers(), response.body());
    } catch (TimeoutException e) {
      future.cancel(true);
      throw timeoutError(e);
    } catch (ExecutionException e) {
      Throwable cause = e.getCause() == null ? e : e.getCause();
      throw cause instanceof HttpTimeoutException ? timeoutError(cause) : networkError(cause);
    } catch (InterruptedException e) {
      future.cancel(true);
      Thread.currentThread().interrupt();
      throw networkError(e);
    }
  }

  private PrawnwireException timeoutError(Throwable cause) {
    return new PrawnwireException(0, "timeout", null, "The request timed out after " + timeout.toMillis() + " ms.", null, cause);
  }

  private static PrawnwireException networkError(Throwable cause) {
    String reason = cause.getMessage() == null ? cause.getClass().getSimpleName() : cause.getMessage();
    return new PrawnwireException(0, "network_error", null, "Could not reach the Prawnwire API: " + reason, null, cause);
  }

  private static PrawnwireException invalidResponse(int status, String message, Throwable cause) {
    return new PrawnwireException(status, "invalid_response", null, message, null, cause);
  }

  /** The error of a non-2xx answer: {@code {ErrorCode, Message}}, {@code {error: {code, message}}} or neither. */
  private static PrawnwireException responseError(Response response) {
    int status = response.status;
    String code = "http_error";
    Integer numericCode = null;
    String message = "Request failed with status " + status + ".";
    JsonNode body = null;
    try {
      body = MAPPER.readTree(response.body);
    } catch (IOException ignored) {
      // Not JSON: keep the generic error.
    }
    if (body != null && body.isObject()) {
      JsonNode errorCode = body.get("ErrorCode");
      JsonNode error = body.get("error");
      if (errorCode != null && errorCode.isNumber()) {
        numericCode = errorCode.intValue();
        code = String.valueOf(numericCode);
        JsonNode text = body.get("Message");
        if (text != null && text.isTextual()) {
          message = text.asText();
        }
      } else if (error != null && error.isObject()) {
        JsonNode errorCodeText = error.get("code");
        JsonNode text = error.get("message");
        if (errorCodeText != null && errorCodeText.isTextual()) {
          code = errorCodeText.asText();
        }
        if (text != null && text.isTextual()) {
          message = text.asText();
        }
      }
    }
    Integer retryAfter = status == 429 ? parseRetryAfter(response.header("retry-after")) : null;
    return new PrawnwireException(status, code, numericCode, message, retryAfter, null);
  }

  /** Whole seconds from a {@code Retry-After} header: a number, or an HTTP date. Anything else is null. */
  static Integer parseRetryAfter(String header) {
    if (header == null) {
      return null;
    }
    String value = header.trim();
    if (DIGITS.matcher(value).matches()) {
      try {
        return Integer.parseInt(value);
      } catch (NumberFormatException e) {
        return Integer.MAX_VALUE;
      }
    }
    try {
      Instant date = ZonedDateTime.parse(value, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant();
      long millis = Duration.between(Instant.now(), date).toMillis();
      return (int) Math.min(Integer.MAX_VALUE, Math.max(0, (millis + 999) / 1000));
    } catch (DateTimeParseException e) {
      return null;
    }
  }

  /** The file name of a {@code Content-Disposition} header: {@code filename*=UTF-8''...} first, else {@code filename="..."}. */
  static String filenameFromDisposition(String disposition) {
    if (disposition == null) {
      return null;
    }
    Matcher star = FILENAME_STAR.matcher(disposition);
    if (star.find()) {
      return percentDecode(star.group(1).trim());
    }
    Matcher quoted = FILENAME_QUOTED.matcher(disposition);
    return quoted.find() ? quoted.group(1) : null;
  }

  private static String percentDecode(String value) {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    byte[] bytes = value.getBytes(StandardCharsets.UTF_8);
    for (int i = 0; i < bytes.length; i++) {
      if (bytes[i] == '%' && i + 2 < bytes.length && isHex(bytes[i + 1]) && isHex(bytes[i + 2])) {
        out.write(Character.digit(bytes[i + 1], 16) << 4 | Character.digit(bytes[i + 2], 16));
        i += 2;
      } else {
        out.write(bytes[i]);
      }
    }
    return new String(out.toByteArray(), StandardCharsets.UTF_8);
  }

  private static boolean isHex(byte b) {
    return Character.digit(b, 16) >= 0;
  }

  private static String readVersion() {
    try (InputStream in = Transport.class.getResourceAsStream("version.properties")) {
      Properties properties = new Properties();
      if (in != null) {
        properties.load(in);
      }
      return properties.getProperty("version", "0").trim();
    } catch (IOException e) {
      return "0";
    }
  }

  private static final class Response {
    final int status;
    private final HttpHeaders headers;
    final byte[] body;

    Response(int status, HttpHeaders headers, byte[] body) {
      this.status = status;
      this.headers = headers;
      this.body = body;
    }

    boolean ok() {
      return status >= 200 && status < 300;
    }

    String header(String name) {
      return headers.firstValue(name).orElse(null);
    }
  }
}
