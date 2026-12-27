package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Reusable blocks for emails. Every method throws {@link PrawnwireException} when the call fails. Bodies and answers are JSON objects under the
 * API's own names, such as {@code user_id}; documents you write ({@code blocks}, {@code steps}, {@code criteria}) are never touched.
 */
public final class Components {
  private final Transport transport;

  Components(Transport transport) {
    this.transport = transport;
  }

  /**
   * List components.
   *
   * @param query the query parameters, under the API's names; a {@code null} value is left out
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list(Map<String, ?> query) {
    return transport.call("GET", "/components", Query.of(query), null, Readers.unwrapped());
  }

  /**
   * List components.
   *
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list() {
    return transport.call("GET", "/components", null, null, Readers.unwrapped());
  }

  /**
   * Create a component.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode create(ObjectNode body) {
    return transport.call("POST", "/components", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * A component and where it is used.
   *
   * @param componentId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode get(String componentId) {
    return transport.call("GET", "/components/" + Wire.encode(componentId), null, null, Readers.unwrapped());
  }

  /**
   * Change a component and its unedited copies.
   *
   * @param componentId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode update(String componentId, ObjectNode body) {
    return transport.call("PATCH", "/components/" + Wire.encode(componentId), null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Delete a component.
   *
   * @param componentId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode delete(String componentId) {
    return transport.call("DELETE", "/components/" + Wire.encode(componentId), null, null, Readers.unwrapped());
  }
}
