package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Custom contact fields. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class Fields {
  private final Transport transport;

  Fields(Transport transport) {
    this.transport = transport;
  }

  /**
   * Lists the custom fields.
   *
   * @return the fields
   */
  public List<ContactField> list() {
    return transport.call("GET", "/fields", null, null, Readers.arrayAt("data", ContactField.class));
  }

  /**
   * Create a contact field.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode create(ObjectNode body) {
    return transport.call("POST", "/fields", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Delete a contact field.
   *
   * @param key the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode delete(String key) {
    return transport.call("DELETE", "/fields/" + Wire.encode(key), null, null, Readers.unwrapped());
  }
}
