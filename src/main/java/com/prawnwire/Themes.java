package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Email themes. Every method throws {@link PrawnwireException} when the call fails. Bodies and answers are JSON objects under the
 * API's own names, such as {@code user_id}; documents you write ({@code blocks}, {@code steps}, {@code criteria}) are never touched.
 */
public final class Themes {
  private final Transport transport;

  Themes(Transport transport) {
    this.transport = transport;
  }

  /**
   * List themes.
   *
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list() {
    return transport.call("GET", "/themes", null, null, Readers.unwrapped());
  }

  /**
   * Create a theme.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode create(ObjectNode body) {
    return transport.call("POST", "/themes", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Change a theme and restyle the emails built with it.
   *
   * @param themeId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode update(String themeId, ObjectNode body) {
    return transport.call("PATCH", "/themes/" + Wire.encode(themeId), null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Delete a theme.
   *
   * @param themeId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode delete(String themeId) {
    return transport.call("DELETE", "/themes/" + Wire.encode(themeId), null, null, Readers.unwrapped());
  }

  /**
   * Make a theme the one new emails start with.
   *
   * @param themeId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode setDefault(String themeId) {
    return transport.call("POST", "/themes/" + Wire.encode(themeId) + "/default", null, null, Readers.unwrapped());
  }
}
