package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Automated flows. Every method throws {@link PrawnwireException} when the call fails. Bodies and answers are JSON objects under the
 * API's own names, such as {@code user_id}; documents you write ({@code blocks}, {@code steps}, {@code criteria}) are never touched.
 */
public final class Flows {
  private final Transport transport;

  Flows(Transport transport) {
    this.transport = transport;
  }

  /**
   * List flows.
   *
   * @param query the query parameters, under the API's names; a {@code null} value is left out
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list(Map<String, ?> query) {
    return transport.call("GET", "/flows", Query.of(query), null, Readers.unwrapped());
  }

  /**
   * List flows.
   *
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode list() {
    return transport.call("GET", "/flows", null, null, Readers.unwrapped());
  }

  /**
   * Create a flow, off.
   *
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode create(ObjectNode body) {
    return transport.call("POST", "/flows", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * A flow with its steps and each email's sends.
   *
   * @param flowId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode get(String flowId) {
    return transport.call("GET", "/flows/" + Wire.encode(flowId), null, null, Readers.unwrapped());
  }

  /**
   * Edit a flow, naming the revision it edits.
   *
   * @param flowId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode update(String flowId, ObjectNode body) {
    return transport.call("PATCH", "/flows/" + Wire.encode(flowId), null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Copy a flow, off.
   *
   * @param flowId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode duplicate(String flowId) {
    return transport.call("POST", "/flows/" + Wire.encode(flowId) + "/duplicate", null, null, Readers.unwrapped());
  }

  /**
   * Turn a flow on.
   *
   * @param flowId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode turnOn(String flowId) {
    return transport.call("POST", "/flows/" + Wire.encode(flowId) + "/turn-on", null, null, Readers.unwrapped());
  }

  /**
   * Turn a flow off.
   *
   * @param flowId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode turnOff(String flowId) {
    return transport.call("POST", "/flows/" + Wire.encode(flowId) + "/turn-off", null, null, Readers.unwrapped());
  }

  /**
   * Pause a flow, keeping every run where it is.
   *
   * @param flowId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode pause(String flowId) {
    return transport.call("POST", "/flows/" + Wire.encode(flowId) + "/pause", null, null, Readers.unwrapped());
  }

  /**
   * Resume a paused flow.
   *
   * @param flowId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode resume(String flowId) {
    return transport.call("POST", "/flows/" + Wire.encode(flowId) + "/resume", null, null, Readers.unwrapped());
  }

  /**
   * End every run of a flow.
   *
   * @param flowId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode stop(String flowId) {
    return transport.call("POST", "/flows/" + Wire.encode(flowId) + "/stop", null, null, Readers.unwrapped());
  }

  /**
   * Add contacts who already match.
   *
   * @param flowId the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode backfill(String flowId, ObjectNode body) {
    return transport.call("POST", "/flows/" + Wire.encode(flowId) + "/backfill", null, body.deepCopy(), Readers.unwrapped());
  }

  /**
   * Runs, each step's results and each split test's lanes.
   *
   * @param flowId the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode report(String flowId) {
    return transport.call("GET", "/flows/" + Wire.encode(flowId) + "/report", null, null, Readers.unwrapped());
  }
}
