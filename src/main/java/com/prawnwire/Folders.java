package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Folders for campaigns, flows and components. Every method throws {@link PrawnwireException} when the call fails. Bodies and answers are JSON objects under the
 * API's own names, such as {@code user_id}; documents you write ({@code blocks}, {@code steps}, {@code criteria}) are never touched.
 */
public final class Folders {
  private final Transport transport;

  Folders(Transport transport) {
    this.transport = transport;
  }

  /**
   * Folders of a kind.
   *
   * @param query the query parameters, under the API's names; a {@code null} value is left out
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list(Map<String, ?> query) {
    return transport.call("GET", "/folders", Query.of(query), null, Readers.unwrapped());
  }

  /**
   * Folders of a kind.
   *
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list() {
    return transport.call("GET", "/folders", null, null, Readers.unwrapped());
  }

  /**
   * Create a folder.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode create(ObjectNode body) {
    return transport.call("POST", "/folders", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Rename a folder.
   *
   * @param folderId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode rename(String folderId, ObjectNode body) {
    return transport.call("PATCH", "/folders/" + Wire.encode(folderId), null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Delete a folder; its items stay.
   *
   * @param folderId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode delete(String folderId) {
    return transport.call("DELETE", "/folders/" + Wire.encode(folderId), null, null, Readers.unwrapped());
  }

  /**
   * Move an item into a folder, or out.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode move(ObjectNode body) {
    return transport.call("POST", "/folders/move", null, body.deepCopy(), Readers.unwrapped());
  }
}
