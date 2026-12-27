package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Images for emails. Every method throws {@link PrawnwireException} when the call fails. Bodies and answers are JSON objects under the
 * API's own names, such as {@code user_id}; documents you write ({@code blocks}, {@code steps}, {@code criteria}) are never touched.
 */
public final class Assets {
  private final Transport transport;

  Assets(Transport transport) {
    this.transport = transport;
  }

  /**
   * Page the image library, newest first.
   *
   * @param query the query parameters, under the API's names; a {@code null} value is left out
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list(Map<String, ?> query) {
    return transport.call("GET", "/assets", Query.of(query), null, Readers.unwrapped());
  }

  /**
   * Page the image library, newest first.
   *
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list() {
    return transport.call("GET", "/assets", null, null, Readers.unwrapped());
  }

  /**
   * Upload an image, prepared for email.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode upload(ObjectNode body) {
    return transport.call("POST", "/assets", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Change an image's name or alt text.
   *
   * @param assetId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode update(String assetId, ObjectNode body) {
    return transport.call("PATCH", "/assets/" + Wire.encode(assetId), null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Remove an image from the library.
   *
   * @param assetId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode delete(String assetId) {
    return transport.call("DELETE", "/assets/" + Wire.encode(assetId), null, null, Readers.unwrapped());
  }
}
