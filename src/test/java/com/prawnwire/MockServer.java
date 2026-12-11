package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/**
 * The conformance mock server (section 3 of the conformance README): a real HTTP server on 127.0.0.1 that answers
 * on a free port. One case at a time: arm it, let the SDK call it, then read how many requests it saw and why any
 * failed.
 */
final class MockServer implements AutoCloseable {
  private static final long HANG_SECONDS = 20;

  private final HttpServer server;
  private final AtomicInteger count = new AtomicInteger();
  private final List<String> mismatches = Collections.synchronizedList(new ArrayList<>());
  private volatile JsonNode armedRequest;
  private volatile JsonNode armedResponse;
  private volatile boolean armed;
  private volatile CountDownLatch release = new CountDownLatch(1);

  MockServer() throws IOException {
    server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
    server.setExecutor(
        Executors.newCachedThreadPool(
            runnable -> {
              Thread thread = new Thread(runnable, "mock-server");
              thread.setDaemon(true);
              return thread;
            }));
    server.createContext("/", this::handle);
    server.start();
  }

  String baseUrl() {
    return "http://127.0.0.1:" + server.getAddress().getPort() + "/v1";
  }

  void arm(JsonNode request, JsonNode response) {
    count.set(0);
    mismatches.clear();
    release = new CountDownLatch(1);
    armedRequest = request;
    armedResponse = response;
    armed = true;
  }

  /** Ends the case: frees any held connection. Returns the number of requests the case saw. */
  int finish() {
    release.countDown();
    return count.get();
  }

  List<String> mismatches() {
    return new ArrayList<>(mismatches);
  }

  @Override
  public void close() {
    release.countDown();
    server.stop(0);
  }

  private void handle(HttpExchange exchange) throws IOException {
    byte[] body;
    try (InputStream in = exchange.getRequestBody()) {
      body = in.readAllBytes();
    }
    count.incrementAndGet();
    JsonNode response = armedResponse;
    String reason = armed ? (armedRequest == null || armedRequest.isNull() ? "this case expects no request" : mismatchReason(armedRequest, exchange, body)) : "no case is armed";
    if (reason != null) {
      mismatches.add(reason);
      send(exchange, 599, Collections.emptyMap(), Transport.MAPPER.writeValueAsBytes(Map.of("mismatch", reason)));
      return;
    }
    String behavior = response.path("behavior").asText("");
    if (behavior.equals("hang")) {
      try {
        release.await(HANG_SECONDS, TimeUnit.SECONDS);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
      exchange.close();
    } else if (behavior.equals("closeConnection")) {
      exchange.close();
    } else {
      byte[] payload;
      if (response.has("body")) {
        payload = Transport.MAPPER.writeValueAsBytes(response.get("body"));
      } else if (response.has("bodyText")) {
        payload = response.get("bodyText").asText().getBytes(StandardCharsets.UTF_8);
      } else {
        payload = Base64.getDecoder().decode(response.get("bodyBase64").asText());
      }
      Map<String, String> headers = new HashMap<>();
      response.path("headers").fields().forEachRemaining(e -> headers.put(e.getKey(), e.getValue().asText()));
      send(exchange, response.get("status").asInt(), headers, payload);
    }
  }

  private static void send(HttpExchange exchange, int status, Map<String, String> headers, byte[] payload)
      throws IOException {
    headers.forEach(
        (name, value) -> {
          if (!name.equalsIgnoreCase("content-length")) {
            exchange.getResponseHeaders().add(name, value);
          }
        });
    exchange.sendResponseHeaders(status, payload.length == 0 ? -1 : payload.length);
    if (payload.length > 0) {
      try (OutputStream out = exchange.getResponseBody()) {
        out.write(payload);
      }
    }
    exchange.close();
  }

  /** Why the request the server saw differs from {@code case.request}, or {@code null} when it matches. */
  private static String mismatchReason(JsonNode expected, HttpExchange exchange, byte[] body) throws IOException {
    String method = exchange.getRequestMethod();
    if (!method.equals(expected.get("method").asText())) {
      return "method " + method + " != " + expected.get("method").asText();
    }
    String rawPath = exchange.getRequestURI().getRawPath();
    String wantPath = "/v1" + expected.get("path").asText();
    if (!rawPath.equals(wantPath)) {
      return "path " + rawPath + " != " + wantPath;
    }

    Map<String, String> query = new HashMap<>();
    String rawQuery = exchange.getRequestURI().getRawQuery();
    if (rawQuery != null && !rawQuery.isEmpty()) {
      for (String pair : rawQuery.split("&", -1)) {
        int equals = pair.indexOf('=');
        String name = URLDecoder.decode(equals < 0 ? pair : pair.substring(0, equals), StandardCharsets.UTF_8);
        String value = equals < 0 ? "" : URLDecoder.decode(pair.substring(equals + 1), StandardCharsets.UTF_8);
        if (query.put(name, value) != null) {
          return "duplicate query parameter " + name + " in " + rawQuery;
        }
      }
    }
    JsonNode wantQuery = expected.get("query");
    JsonNode wantMatches = expected.path("queryMatches");
    TreeSet<String> wantNames = new TreeSet<>();
    wantQuery.fieldNames().forEachRemaining(wantNames::add);
    wantMatches.fieldNames().forEachRemaining(wantNames::add);
    if (!new TreeSet<>(query.keySet()).equals(wantNames)) {
      return "query keys " + new TreeSet<>(query.keySet()) + " != " + wantNames;
    }
    for (Iterator<Map.Entry<String, JsonNode>> it = wantQuery.fields(); it.hasNext(); ) {
      Map.Entry<String, JsonNode> e = it.next();
      if (!query.get(e.getKey()).equals(e.getValue().asText())) {
        return "query " + e.getKey() + "=" + query.get(e.getKey()) + " != " + e.getValue().asText();
      }
    }
    for (Iterator<Map.Entry<String, JsonNode>> it = wantMatches.fields(); it.hasNext(); ) {
      Map.Entry<String, JsonNode> e = it.next();
      if (!Pattern.compile(e.getValue().asText()).matcher(query.get(e.getKey())).find()) {
        return "query " + e.getKey() + "=" + query.get(e.getKey()) + " does not match " + e.getValue().asText();
      }
    }

    Headers headers = exchange.getRequestHeaders();
    for (Iterator<Map.Entry<String, JsonNode>> it = expected.path("headers").fields(); it.hasNext(); ) {
      Map.Entry<String, JsonNode> e = it.next();
      String seen = headers.getFirst(e.getKey());
      if (e.getKey().equalsIgnoreCase("content-type") && seen != null) {
        seen = seen.split(";")[0].trim();
      }
      if (!e.getValue().asText().equals(seen)) {
        return "header " + e.getKey() + "=" + seen + " != " + e.getValue().asText();
      }
    }
    for (Iterator<Map.Entry<String, JsonNode>> it = expected.path("headersMatch").fields(); it.hasNext(); ) {
      Map.Entry<String, JsonNode> e = it.next();
      String seen = headers.getFirst(e.getKey());
      if (seen == null || !Pattern.compile(e.getValue().asText()).matcher(seen).find()) {
        return "header " + e.getKey() + "=" + seen + " does not match " + e.getValue().asText();
      }
    }

    if (expected.has("body")) {
      JsonNode parsed;
      try {
        parsed = Transport.MAPPER.readTree(body);
      } catch (IOException e) {
        return "body is not JSON: " + new String(body, StandardCharsets.UTF_8);
      }
      if (!Json.same(parsed, expected.get("body"))) {
        return "body " + parsed + " != " + expected.get("body");
      }
    } else {
      if (body.length > 0) {
        return "unexpected body " + new String(body, StandardCharsets.UTF_8);
      }
      if (headers.getFirst("content-type") != null) {
        return "a request without a body sent a content-type";
      }
    }
    return null;
  }
}
