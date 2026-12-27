package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Your own templates, for sending with {@link Emails#sendWithTemplate(SendWithTemplateRequest)}. Needs the {@code templates} scope. Every method throws {@link PrawnwireException} when the call fails. Bodies and answers are JSON objects under the
 * API's own names, such as {@code user_id}; documents you write ({@code blocks}, {@code steps}, {@code criteria}) are never touched.
 */
public final class Templates {
  private final Transport transport;

  Templates(Transport transport) {
    this.transport = transport;
  }

  /**
   * List templates.
   *
   * @param query the query parameters, under the API's names; a {@code null} value is left out
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list(Map<String, ?> query) {
    return transport.call("GET", "/templates", Query.of(query), null, Readers.unwrapped());
  }

  /**
   * List templates.
   *
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list() {
    return transport.call("GET", "/templates", null, null, Readers.unwrapped());
  }

  /**
   * Create a template.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode create(ObjectNode body) {
    return transport.call("POST", "/templates", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Validate template content.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode validate(ObjectNode body) {
    return transport.call("POST", "/templates/validate", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Counts for a template.
   *
   * @param templateIdOrAlias the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode stats(String templateIdOrAlias) {
    return transport.call("GET", "/templates/" + Wire.encode(templateIdOrAlias) + "/stats", null, null, Readers.unwrapped());
  }

  /**
   * Get a template.
   *
   * @param templateIdOrAlias the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode get(String templateIdOrAlias) {
    return transport.call("GET", "/templates/" + Wire.encode(templateIdOrAlias), null, null, Readers.unwrapped());
  }

  /**
   * Edit a template.
   *
   * @param templateIdOrAlias the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode edit(String templateIdOrAlias, ObjectNode body) {
    return transport.call("PUT", "/templates/" + Wire.encode(templateIdOrAlias), null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Delete a template.
   *
   * @param templateIdOrAlias the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode delete(String templateIdOrAlias) {
    return transport.call("DELETE", "/templates/" + Wire.encode(templateIdOrAlias), null, null, Readers.unwrapped());
  }
}
