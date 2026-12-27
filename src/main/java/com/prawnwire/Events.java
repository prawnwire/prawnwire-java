package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Events about your contacts. They start flows and show in a contact's history. Every method throws {@link PrawnwireException} when the call fails. Bodies and answers are JSON objects under the
 * API's own names, such as {@code user_id}; documents you write ({@code blocks}, {@code steps}, {@code criteria}) are never touched.
 */
public final class Events {
  private final Transport transport;

  Events(Transport transport) {
    this.transport = transport;
  }

  /**
   * Send an event about a contact.
   *
   * @param event the event; its {@code idempotency_key}, when set, is sent as the {@code Idempotency-Key} header
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode send(ObjectNode event) {
    ObjectNode body = event.deepCopy();
    JsonNode key = body.remove("idempotency_key");
    Map<String, String> headers = key == null || key.isNull() ? null : Collections.singletonMap("Idempotency-Key", key.asText());
    return transport.call("POST", "/events", null, body, headers, Readers.unwrapped());
  }

  /**
   * Record up to 1,000 events.
   *
   * @param events the items, as the API takes them
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode batch(List<ObjectNode> events) {
    ObjectNode body = Body.object();
    ArrayNode items = body.putArray("events");
    events.forEach(item -> items.add(item.deepCopy()));
    return transport.call("POST", "/events/batch", null, body, Readers.unwrapped());
  }

  /**
   * List event names.
   *
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode names() {
    return transport.call("GET", "/events/names", null, null, Readers.unwrapped());
  }

  /**
   * Declare an event name and its property types.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode declare(ObjectNode body) {
    return transport.call("POST", "/events/names", null, body.deepCopy(), Readers.unwrapped());
  }
}
