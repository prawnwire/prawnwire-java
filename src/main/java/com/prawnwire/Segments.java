package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Saved segments of a list. Every method throws {@link PrawnwireException} when the call fails. Bodies and answers are JSON objects under the
 * API's own names, such as {@code user_id}; documents you write ({@code blocks}, {@code steps}, {@code criteria}) are never touched.
 */
public final class Segments {
  private final Transport transport;

  Segments(Transport transport) {
    this.transport = transport;
  }

  /**
   * A list's segments.
   *
   * @param query the query parameters, under the API's names; a {@code null} value is left out
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list(Map<String, ?> query) {
    return transport.call("GET", "/segments", Query.of(query), null, Readers.unwrapped());
  }

  /**
   * A list's segments.
   *
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list() {
    return transport.call("GET", "/segments", null, null, Readers.unwrapped());
  }

  /**
   * Save a segment.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode create(ObjectNode body) {
    return transport.call("POST", "/segments", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Count who criteria match, before saving.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode count(ObjectNode body) {
    return transport.call("POST", "/segments/count", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Change a segment.
   *
   * @param segmentId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode update(String segmentId, ObjectNode body) {
    return transport.call("PATCH", "/segments/" + Wire.encode(segmentId), null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Delete a segment no campaign, flow or goal uses.
   *
   * @param segmentId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode delete(String segmentId) {
    return transport.call("DELETE", "/segments/" + Wire.encode(segmentId), null, null, Readers.unwrapped());
  }
}
