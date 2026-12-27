package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Render, check and test an email before it goes out. Every method throws {@link PrawnwireException} when the call fails. Bodies and answers are JSON objects under the
 * API's own names, such as {@code user_id}; documents you write ({@code blocks}, {@code steps}, {@code criteria}) are never touched.
 */
public final class Newsletters {
  private final Transport transport;

  Newsletters(Transport transport) {
    this.transport = transport;
  }

  /**
   * Render an email as one reader gets it.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode render(ObjectNode body) {
    return transport.call("POST", "/newsletters/render", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Run the pre-send checks.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode check(ObjectNode body) {
    return transport.call("POST", "/newsletters/check", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Send a test copy of a campaign to the team.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode test(ObjectNode body) {
    return transport.call("POST", "/newsletters/test", null, body.deepCopy(), Readers.unwrapped());
  }
}
