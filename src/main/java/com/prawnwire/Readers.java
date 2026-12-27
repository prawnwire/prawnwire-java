package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.util.List;

/** The ways an answer becomes a result. Each throws {@link IOException} when the answer has the wrong shape. */
final class Readers {
  private Readers() {}

  /** The whole answer is one object of this type. */
  static <T> Transport.Reader<T> object(Class<T> type) {
    return root -> {
      if (!root.isObject()) {
        throw new IOException("Expected a JSON object.");
      }
      return Transport.MAPPER.treeToValue(root, type);
    };
  }

  /** The object is the member {@code field} of the answer ({@code data} for most single items). */
  static <T> Transport.Reader<T> objectAt(String field, Class<T> type) {
    return root -> {
      JsonNode item = root.get(field);
      if (item == null || !item.isObject()) {
        throw new IOException("Missing " + field + ".");
      }
      return Transport.MAPPER.treeToValue(item, type);
    };
  }

  /** The whole answer is an array of this type. */
  static <T> Transport.Reader<List<T>> array(Class<T> type) {
    return root -> Transport.MAPPER.readerForListOf(type).readValue(root);
  }

  /** The array is the member {@code field} of the answer ({@code data} for most lists). */
  static <T> Transport.Reader<List<T>> arrayAt(String field, Class<T> type) {
    return root -> {
      JsonNode items = root.get(field);
      if (items == null) {
        throw new IOException("Missing " + field + ".");
      }
      return Transport.MAPPER.readerForListOf(type).readValue(items);
    };
  }

  /** The whole answer as a tree, or its {@code data} when that is all there is. */
  static Transport.Reader<JsonNode> unwrapped() {
    return root -> root.isObject() && root.size() == 1 && root.has("data") ? root.get("data") : root;
  }

  /** The answer is discarded ({@code {"ok": true}}, {@code {"deleted": true}}). */
  static Transport.Reader<Void> nothing() {
    return root -> null;
  }
}
