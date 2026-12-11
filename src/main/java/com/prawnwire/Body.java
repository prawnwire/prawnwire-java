package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collection;

/**
 * Helpers for building a JSON request body. A value the caller did not set ({@code null}) is left out of the
 * body, never sent as {@code null}; a caller who means {@code null} uses {@link ObjectNode#putNull}.
 */
final class Body {
  private Body() {}

  static ObjectNode object() {
    return Transport.MAPPER.createObjectNode();
  }

  static ObjectNode put(ObjectNode node, String name, String value) {
    if (value != null) {
      node.put(name, value);
    }
    return node;
  }

  static ObjectNode put(ObjectNode node, String name, Integer value) {
    if (value != null) {
      node.put(name, value.intValue());
    }
    return node;
  }

  static ObjectNode put(ObjectNode node, String name, Boolean value) {
    if (value != null) {
      node.put(name, value.booleanValue());
    }
    return node;
  }

  /** A list of strings as a JSON array, or nothing when the list was not set. */
  static ObjectNode putStrings(ObjectNode node, String name, Collection<String> values) {
    if (values != null) {
      ArrayNode array = node.putArray(name);
      values.forEach(array::add);
    }
    return node;
  }

  /** The object member {@code name}, created on first use. */
  static ObjectNode object(ObjectNode node, String name) {
    JsonNode existing = node.get(name);
    return existing instanceof ObjectNode ? (ObjectNode) existing : node.putObject(name);
  }

  /** The array member {@code name}, created on first use. */
  static ArrayNode array(ObjectNode node, String name) {
    JsonNode existing = node.get(name);
    return existing instanceof ArrayNode ? (ArrayNode) existing : node.putArray(name);
  }

  /** A map as a JSON object. Its keys and its {@code null} values are kept as they are. */
  static JsonNode of(Object value) {
    return Transport.MAPPER.valueToTree(value);
  }
}
