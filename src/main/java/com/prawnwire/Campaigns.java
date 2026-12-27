package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Newsletter campaigns. Every method throws {@link PrawnwireException} when the call fails. Bodies and answers are JSON objects under the
 * API's own names, such as {@code user_id}; documents you write ({@code blocks}, {@code steps}, {@code criteria}) are never touched.
 */
public final class Campaigns {
  private final Transport transport;

  Campaigns(Transport transport) {
    this.transport = transport;
  }

  /**
   * List campaigns, newest first.
   *
   * @param query the query parameters, under the API's names; a {@code null} value is left out
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list(Map<String, ?> query) {
    return transport.call("GET", "/campaigns", Query.of(query), null, Readers.unwrapped());
  }

  /**
   * List campaigns, newest first.
   *
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list() {
    return transport.call("GET", "/campaigns", null, null, Readers.unwrapped());
  }

  /**
   * Create a draft.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode create(ObjectNode body) {
    return transport.call("POST", "/campaigns", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * A campaign with its body.
   *
   * @param campaignId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode get(String campaignId) {
    return transport.call("GET", "/campaigns/" + Wire.encode(campaignId), null, null, Readers.unwrapped());
  }

  /**
   * Edit a draft, naming the revision it edits.
   *
   * @param campaignId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode update(String campaignId, ObjectNode body) {
    return transport.call("PATCH", "/campaigns/" + Wire.encode(campaignId), null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Copy a campaign into a new draft.
   *
   * @param campaignId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode duplicate(String campaignId) {
    return transport.call("POST", "/campaigns/" + Wire.encode(campaignId) + "/duplicate", null, null, Readers.unwrapped());
  }

  /**
   * Send a draft to its checks.
   *
   * @param campaignId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode submit(String campaignId, ObjectNode body) {
    return transport.call("POST", "/campaigns/" + Wire.encode(campaignId) + "/submit", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Send a draft to its checks.
   *
   * @param campaignId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode submit(String campaignId) {
    return transport.call("POST", "/campaigns/" + Wire.encode(campaignId) + "/submit", null, null, Readers.unwrapped());
  }

  /**
   * Send a draft to its checks, to start at a set time.
   *
   * @param campaignId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode schedule(String campaignId, ObjectNode body) {
    return transport.call("POST", "/campaigns/" + Wire.encode(campaignId) + "/schedule", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Pause a scheduled or sending campaign.
   *
   * @param campaignId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode pause(String campaignId) {
    return transport.call("POST", "/campaigns/" + Wire.encode(campaignId) + "/pause", null, null, Readers.unwrapped());
  }

  /**
   * Continue a campaign you paused.
   *
   * @param campaignId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode resume(String campaignId) {
    return transport.call("POST", "/campaigns/" + Wire.encode(campaignId) + "/resume", null, null, Readers.unwrapped());
  }

  /**
   * Stop a campaign for good.
   *
   * @param campaignId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode cancel(String campaignId) {
    return transport.call("POST", "/campaigns/" + Wire.encode(campaignId) + "/cancel", null, null, Readers.unwrapped());
  }

  /**
   * Where a campaign stands and how it did.
   *
   * @param campaignId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode report(String campaignId) {
    return transport.call("GET", "/campaigns/" + Wire.encode(campaignId) + "/report", null, null, Readers.unwrapped());
  }

  /**
   * Attach a goal to a campaign before it sends, or detach it.
   *
   * @param campaignId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode attachGoal(String campaignId, ObjectNode body) {
    return transport.call("POST", "/campaigns/" + Wire.encode(campaignId) + "/goal", null, body.deepCopy(), Readers.unwrapped());
  }
}
