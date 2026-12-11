package com.prawnwire;

import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * Verifying the signature of a webhook Prawnwire sends to your endpoint.
 *
 * <p>Each delivery carries {@code Prawnwire-Signature: t=<unix seconds>,v1=<hex>}. The signature is the HMAC
 * SHA-256 of {@code <t>.<body>}, keyed with the whole endpoint secret including its {@code whsec_} prefix.
 * Pass the body exactly as received, before any JSON parsing.
 */
public final class Webhooks {
  /** How far the signed time may be from now, in seconds, unless you say otherwise: 300. */
  public static final long DEFAULT_TOLERANCE_SECONDS = 300;

  private Webhooks() {}

  /**
   * Checks the {@code Prawnwire-Signature} header of a delivery, with the default tolerance and the clock.
   *
   * @param payload the request body exactly as received, taken as UTF-8 text
   * @param header the value of the {@code Prawnwire-Signature} header
   * @param secret the endpoint secret, {@code whsec_...}
   * @return {@code true} only for a genuine, fresh signature; a malformed header, a wrong signature and an
   *     expired one all give {@code false}. Nothing is thrown for bad input.
   */
  public static boolean verifySignature(String payload, String header, String secret) {
    return verifySignature(payload, header, secret, DEFAULT_TOLERANCE_SECONDS);
  }

  /**
   * Checks the header with your own tolerance and the clock.
   *
   * @param payload the request body exactly as received, taken as UTF-8 text
   * @param header the value of the {@code Prawnwire-Signature} header
   * @param secret the endpoint secret, {@code whsec_...}
   * @param toleranceSeconds how far the signed time may be from now, either way; exactly that old is accepted
   * @return {@code true} only for a genuine, fresh signature
   */
  public static boolean verifySignature(String payload, String header, String secret, long toleranceSeconds) {
    return verifySignature(payload, header, secret, toleranceSeconds, Instant.now().getEpochSecond());
  }

  /**
   * Checks the header at a given time, which is how a test fixes the clock.
   *
   * @param payload the request body exactly as received, taken as UTF-8 text
   * @param header the value of the {@code Prawnwire-Signature} header
   * @param secret the endpoint secret, {@code whsec_...}
   * @param toleranceSeconds how far the signed time may be from now, either way; exactly that old is accepted
   * @param nowEpochSeconds the current Unix time in seconds
   * @return {@code true} only for a genuine, fresh signature
   */
  public static boolean verifySignature(
      String payload, String header, String secret, long toleranceSeconds, long nowEpochSeconds) {
    return payload != null
        && verifySignature(payload.getBytes(StandardCharsets.UTF_8), header, secret, toleranceSeconds, nowEpochSeconds);
  }

  /**
   * Checks the header of a delivery whose body you hold as bytes, with the default tolerance and the clock.
   *
   * @param payload the request body exactly as received
   * @param header the value of the {@code Prawnwire-Signature} header
   * @param secret the endpoint secret, {@code whsec_...}
   * @return {@code true} only for a genuine, fresh signature
   */
  public static boolean verifySignature(byte[] payload, String header, String secret) {
    return verifySignature(payload, header, secret, DEFAULT_TOLERANCE_SECONDS, Instant.now().getEpochSecond());
  }

  /**
   * Checks the header of a delivery whose body you hold as bytes, at a given time.
   *
   * @param payload the request body exactly as received
   * @param header the value of the {@code Prawnwire-Signature} header
   * @param secret the endpoint secret, {@code whsec_...}
   * @param toleranceSeconds how far the signed time may be from now, either way; exactly that old is accepted
   * @param nowEpochSeconds the current Unix time in seconds
   * @return {@code true} only for a genuine, fresh signature
   */
  public static boolean verifySignature(
      byte[] payload, String header, String secret, long toleranceSeconds, long nowEpochSeconds) {
    if (payload == null || header == null || secret == null) {
      return false;
    }
    String timestamp = null;
    String signature = null;
    for (String part : header.split(",", -1)) {
      int equals = part.indexOf('=');
      if (equals < 0) {
        continue;
      }
      String name = part.substring(0, equals).trim();
      String value = part.substring(equals + 1).trim();
      if (name.equals("t") && timestamp == null) {
        timestamp = value;
      } else if (name.equals("v1") && signature == null) {
        signature = value;
      }
    }
    if (timestamp == null || signature == null || !timestamp.matches("[0-9]+") || !signature.matches("([0-9a-fA-F]{2})+")) {
      return false;
    }
    long signedAt;
    try {
      signedAt = Long.parseLong(timestamp);
    } catch (NumberFormatException e) {
      return false;
    }
    if (Math.abs(nowEpochSeconds - signedAt) > toleranceSeconds) {
      return false;
    }
    byte[] expected = hmac(secret, timestamp, payload);
    return MessageDigest.isEqual(expected, hex(signature));
  }

  private static byte[] hmac(String secret, String timestamp, byte[] payload) {
    try {
      Mac mac = Mac.getInstance("HmacSHA256");
      mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
      mac.update((timestamp + ".").getBytes(StandardCharsets.UTF_8));
      return mac.doFinal(payload);
    } catch (NoSuchAlgorithmException | InvalidKeyException e) {
      throw new IllegalStateException("HmacSHA256 is not available", e);
    }
  }

  private static byte[] hex(String text) {
    byte[] out = new byte[text.length() / 2];
    for (int i = 0; i < out.length; i++) {
      out[i] = (byte) Integer.parseInt(text.substring(2 * i, 2 * i + 2), 16);
    }
    return out;
  }
}
