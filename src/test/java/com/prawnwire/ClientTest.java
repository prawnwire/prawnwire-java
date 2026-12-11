package com.prawnwire;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ClientTest {
  private static final String KEY = "pw_live_abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQ";

  @Test
  void theApiKeyIsNeverPrinted() {
    Prawnwire client = new Prawnwire(KEY);
    assertFalse(client.toString().contains(KEY));
    assertFalse(client.toString().contains("pw_live"));
  }

  @Test
  void aMissingKeyIsAnErrorWithStatusZero() {
    PrawnwireException error = assertThrows(PrawnwireException.class, () -> Prawnwire.builder().environment(Map.of()).build());
    assertEquals(0, error.getStatus());
    assertEquals("missing_api_key", error.getCode());
    assertNull(error.getNumericCode());
  }

  @Test
  void secretsAreHiddenFromToString() throws IOException {
    String secret = "whsec_do_not_print_me";
    CreatedAgentWebhook webhook =
        Transport.MAPPER.readValue(
            "{\"id\":\"w1\",\"url\":\"https://example.com/hook\",\"events\":[],\"secret\":\"" + secret + "\"}",
            CreatedAgentWebhook.class);
    assertEquals(secret, webhook.getSecret());
    assertFalse(webhook.toString().contains(secret));
    assertTrue(webhook.toString().contains("https://example.com/hook"));

    MailboxKey key = Transport.MAPPER.readValue("{\"id\":\"k1\",\"key\":\"pwmk_do_not_print_me\"}", MailboxKey.class);
    assertFalse(key.toString().contains("pwmk_do_not_print_me"));
  }

  @Test
  void unknownFieldsAndEnumValuesAreAccepted() throws IOException {
    Domain domain = Transport.MAPPER.readValue("{\"domain\":\"example.com\",\"status\":\"a_status_from_the_future\",\"extra\":{\"x\":1}}", Domain.class);
    assertEquals("a_status_from_the_future", domain.getStatus());
    assertNull(domain.getVerifiedAt());
  }

  @Test
  void retryAfterReadsSecondsAndHttpDates() {
    assertEquals(7, Transport.parseRetryAfter("7"));
    assertNull(Transport.parseRetryAfter("soon"));
    assertNull(Transport.parseRetryAfter(null));
    String past = DateTimeFormatter.RFC_1123_DATE_TIME.format(ZonedDateTime.ofInstant(Instant.now().minusSeconds(60), ZoneOffset.UTC));
    assertEquals(0, Transport.parseRetryAfter(past));
    String future = DateTimeFormatter.RFC_1123_DATE_TIME.format(ZonedDateTime.ofInstant(Instant.now().plusSeconds(120), ZoneOffset.UTC));
    int seconds = Transport.parseRetryAfter(future);
    assertTrue(seconds > 100 && seconds <= 120, "seconds until the date: " + seconds);
  }

  @Test
  void aWebhookCheckNeverThrowsOnBadInput() {
    assertFalse(Webhooks.verifySignature((String) null, "t=1,v1=00", "whsec_x"));
    assertFalse(Webhooks.verifySignature("{}", null, "whsec_x"));
    assertFalse(Webhooks.verifySignature("{}", "t=1,v1=00", null));
    assertFalse(Webhooks.verifySignature("{}", "t=99999999999999999999,v1=00", "whsec_x", 300, 0));
  }
}
