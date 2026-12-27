package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Goals a campaign is measured against. Every method throws {@link PrawnwireException} when the call fails. Bodies and answers are JSON objects under the
 * API's own names, such as {@code user_id}; documents you write ({@code blocks}, {@code steps}, {@code criteria}) are never touched.
 */
public final class Goals {
  private final Transport transport;

  Goals(Transport transport) {
    this.transport = transport;
  }

  /**
   * Goals.
   *
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list() {
    return transport.call("GET", "/goals", null, null, Readers.unwrapped());
  }

  /**
   * Create a goal.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode create(ObjectNode body) {
    return transport.call("POST", "/goals", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Change a goal.
   *
   * @param goalId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode update(String goalId, ObjectNode body) {
    return transport.call("PATCH", "/goals/" + Wire.encode(goalId), null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Delete a goal.
   *
   * @param goalId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode delete(String goalId) {
    return transport.call("DELETE", "/goals/" + Wire.encode(goalId), null, null, Readers.unwrapped());
  }
}
