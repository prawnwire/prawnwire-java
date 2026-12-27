package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Newsletter lists. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class Lists {
  private final Transport transport;

  Lists(Transport transport) {
    this.transport = transport;
  }

  /**
   * Lists the newsletter lists.
   *
   * @return the lists
   */
  public List<MailingList> list() {
    return transport.call("GET", "/lists", null, null, Readers.arrayAt("data", MailingList.class));
  }

  /**
   * Create a list.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode create(ObjectNode body) {
    return transport.call("POST", "/lists", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * A list with its settings.
   *
   * @param listId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode get(String listId) {
    return transport.call("GET", "/lists/" + Wire.encode(listId), null, null, Readers.unwrapped());
  }

  /**
   * Change a list.
   *
   * @param listId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode update(String listId, ObjectNode body) {
    return transport.call("PATCH", "/lists/" + Wire.encode(listId), null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Delete a list; its contacts stay.
   *
   * @param listId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode delete(String listId) {
    return transport.call("DELETE", "/lists/" + Wire.encode(listId), null, null, Readers.unwrapped());
  }

  /**
   * Give a list its own footer, or null for the default.
   *
   * @param listId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode setFooter(String listId, ObjectNode body) {
    return transport.call("PUT", "/lists/" + Wire.encode(listId) + "/footer", null, body.deepCopy(), Readers.unwrapped());
  }
}
