package com.prawnwire;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

/**
 * Runs every case of {@code cases.json} against a real local HTTP server, and every webhook signature vector.
 * The last test of each factory fails unless every entry of the file ran.
 */
class ConformanceTest {
  /** The shared missing-key message names the Node constructor. This SDK words it its own way. */
  private static final Map<String, String> OWN_MESSAGES =
      Map.of(
          "No API key. Pass one to new Prawnwire(apiKey) or set the PRAWNWIRE_API_KEY environment variable.",
          "No API key. Pass one to new Prawnwire(apiKey) or Prawnwire.builder().apiKey(apiKey), "
              + "or set the PRAWNWIRE_API_KEY environment variable.");

  private static JsonNode file;
  private static MockServer server;

  @BeforeAll
  static void start() throws IOException {
    try (InputStream in = ConformanceTest.class.getResourceAsStream("/cases.json")) {
      file = Transport.MAPPER.readTree(in);
    }
    server = new MockServer();
  }

  @AfterAll
  static void stop() {
    server.close();
  }

  @TestFactory
  Stream<DynamicTest> cases() {
    JsonNode cases = file.get("cases");
    Set<String> ran = new HashSet<>();
    Stream<DynamicTest> each =
        stream(cases)
            .map(
                c ->
                    DynamicTest.dynamicTest(
                        c.get("id").asText(),
                        () -> {
                          run(c);
                          assertTrue(ran.add(c.get("id").asText()), "ran twice: " + c.get("id"));
                        }));
    DynamicTest all =
        DynamicTest.dynamicTest(
            "every case ran",
            () -> {
              Set<String> ids = stream(cases).map(c -> c.get("id").asText()).collect(Collectors.toSet());
              assertEquals(cases.size(), ids.size(), "case ids are not unique");
              assertEquals(cases.size(), ran.size(), "cases executed");
              assertEquals(ids, ran);
            });
    return Stream.concat(each, Stream.of(all));
  }

  @TestFactory
  Stream<DynamicTest> webhookSignatures() {
    JsonNode vectors = file.get("webhookSignatureCases");
    Set<String> ran = new HashSet<>();
    Stream<DynamicTest> each =
        stream(vectors)
            .map(
                v ->
                    DynamicTest.dynamicTest(
                        v.get("id").asText(),
                        () -> {
                          String payload = v.get("payload").asText();
                          boolean valid = v.get("valid").asBoolean();
                          long tolerance = v.get("toleranceSeconds").asLong();
                          long now = v.get("now").asLong();
                          String header = v.get("header").asText();
                          String secret = v.get("secret").asText();
                          assertEquals(valid, Webhooks.verifySignature(payload, header, secret, tolerance, now), v.get("description").asText());
                          assertEquals(
                              valid,
                              Webhooks.verifySignature(payload.getBytes(StandardCharsets.UTF_8), header, secret, tolerance, now),
                              "bytes: " + v.get("description").asText());
                          ran.add(v.get("id").asText());
                        }));
    DynamicTest all =
        DynamicTest.dynamicTest(
            "every webhook vector ran",
            () -> {
              assertEquals(vectors.size(), ran.size(), "webhook vectors executed");
              assertEquals(stream(vectors).map(v -> v.get("id").asText()).collect(Collectors.toSet()), ran);
            });
    return Stream.concat(each, Stream.of(all));
  }

  private static Stream<JsonNode> stream(JsonNode array) {
    return java.util.stream.StreamSupport.stream(array.spliterator(), false);
  }

  private static void run(JsonNode c) throws IOException {
    JsonNode expect = c.get("expect");
    String description = c.get("id").asText() + ": " + c.get("description").asText();
    server.arm(c.get("request"), c.get("response"));
    Object result = null;
    PrawnwireException error = null;
    try {
      result = call(c);
    } catch (PrawnwireException e) {
      error = e;
    } finally {
      int count = server.finish();
      assertTrue(server.mismatches().isEmpty(), description + ": " + server.mismatches());
      boolean construct = c.get("operation").asText().equals("client.construct");
      assertEquals(expect.has("requestCount") ? expect.get("requestCount").asInt() : construct ? 0 : 1, count, description + ": request count");
    }

    if (expect.has("error")) {
      assertNotNull(error, description + ": expected an error, got " + result);
      checkError(description, expect.get("error"), error);
    } else {
      if (error != null) {
        fail(description + ": unexpected " + error.getCode() + " " + error.getMessage(), error);
      }
      JsonNode actual = Json.neutral(result);
      JsonNode wanted = expect.get("result");
      assertTrue(Json.matches(actual, wanted), description + ": " + actual + " != " + wanted);
      for (JsonNode key : expect.path("absentKeys")) {
        assertFalse(hasKey(result, key.asText()), description + ": " + key.asText() + " must be absent");
      }
    }
  }

  /** {@code absentKeys}: a member the API left out. Only {@code CreatedAgentMailbox.hasMailboxKey()} can tell. */
  private static boolean hasKey(Object result, String key) {
    assertTrue(result instanceof CreatedAgentMailbox && key.equals("mailboxKey"), "no way to tell " + key + " is absent");
    return ((CreatedAgentMailbox) result).hasMailboxKey();
  }

  private static Object call(JsonNode c) {
    JsonNode config = c.path("client");
    Prawnwire.Builder builder = Prawnwire.builder();
    builder.apiKey(config.has("apiKey") ? (config.get("apiKey").isNull() ? null : config.get("apiKey").asText()) : file.get("constants").get("apiKey").asText());
    Map<String, String> environment = new HashMap<>();
    config.path("env").fields().forEachRemaining(e -> environment.put(e.getKey(), e.getValue().asText()));
    builder.environment(environment);
    builder.baseUrl(config.path("baseUrl").asText("{MOCK_BASE}").replace("{MOCK_BASE}", server.baseUrl()));
    if (config.has("timeoutMs")) {
      builder.timeout(Duration.ofMillis(config.get("timeoutMs").asLong()));
    }
    Prawnwire client = builder.build();
    String operation = c.get("operation").asText();
    return operation.equals("client.construct") ? null : Operations.call(client, operation, c.get("input"));
  }

  private static void checkError(String description, JsonNode want, PrawnwireException error) {
    assertEquals(want.get("status").asInt(), error.getStatus(), description + ": status");
    JsonNode code = want.get("code");
    if (code.isNumber()) {
      assertNotNull(error.getNumericCode(), description + ": the code must be a number");
      assertEquals(code.asInt(), error.getNumericCode().intValue(), description + ": code");
      assertEquals(code.asText(), error.getCode(), description + ": code as text");
    } else {
      assertNull(error.getNumericCode(), description + ": the code must be a string");
      assertEquals(code.asText(), error.getCode(), description + ": code");
    }
    String message = OWN_MESSAGES.getOrDefault(want.get("message").asText(), want.get("message").asText());
    if (want.has("messageExact") && !want.get("messageExact").asBoolean()) {
      assertTrue(error.getMessage().startsWith(message), description + ": message " + error.getMessage());
    } else {
      assertEquals(message, error.getMessage(), description + ": message");
    }
    if (want.get("retryAfter").isNull()) {
      assertNull(error.getRetryAfter(), description + ": retryAfter");
    } else {
      assertEquals(want.get("retryAfter").asInt(), error.getRetryAfter(), description + ": retryAfter");
    }
  }
}
