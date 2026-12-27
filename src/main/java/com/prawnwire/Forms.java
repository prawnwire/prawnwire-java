package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Signup forms. Every method throws {@link PrawnwireException} when the call fails. Bodies and answers are JSON objects under the
 * API's own names, such as {@code user_id}; documents you write ({@code blocks}, {@code steps}, {@code criteria}) are never touched.
 */
public final class Forms {
  private final Transport transport;

  Forms(Transport transport) {
    this.transport = transport;
  }

  /**
   * Signup forms, each with its address.
   *
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list() {
    return transport.call("GET", "/forms", null, null, Readers.unwrapped());
  }

  /**
   * Create a signup form.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode create(ObjectNode body) {
    return transport.call("POST", "/forms", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Change a signup form.
   *
   * @param formId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode update(String formId, ObjectNode body) {
    return transport.call("PATCH", "/forms/" + Wire.encode(formId), null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Delete a signup form.
   *
   * @param formId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode delete(String formId) {
    return transport.call("DELETE", "/forms/" + Wire.encode(formId), null, null, Readers.unwrapped());
  }
}
