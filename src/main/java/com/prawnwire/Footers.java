package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Email footers. Every method throws {@link PrawnwireException} when the call fails. Bodies and answers are JSON objects under the
 * API's own names, such as {@code user_id}; documents you write ({@code blocks}, {@code steps}, {@code criteria}) are never touched.
 */
public final class Footers {
  private final Transport transport;

  Footers(Transport transport) {
    this.transport = transport;
  }

  /**
   * List footers.
   *
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list() {
    return transport.call("GET", "/footers", null, null, Readers.unwrapped());
  }

  /**
   * Create a footer.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode create(ObjectNode body) {
    return transport.call("POST", "/footers", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Change a footer and the emails that use it.
   *
   * @param footerId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode update(String footerId, ObjectNode body) {
    return transport.call("PATCH", "/footers/" + Wire.encode(footerId), null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Delete a footer.
   *
   * @param footerId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode delete(String footerId) {
    return transport.call("DELETE", "/footers/" + Wire.encode(footerId), null, null, Readers.unwrapped());
  }

  /**
   * Make a footer the organization's default.
   *
   * @param footerId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode setDefault(String footerId) {
    return transport.call("POST", "/footers/" + Wire.encode(footerId) + "/default", null, null, Readers.unwrapped());
  }
}
