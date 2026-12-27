package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * The addresses the organization will not send to. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class Suppressions {
  private final Transport transport;

  Suppressions(Transport transport) {
    this.transport = transport;
  }

  /**
   * Lists every suppressed address.
   *
   * @return the suppressions
   */
  public List<Suppression> list() {
    return list(ListSuppressionsRequest.builder().build());
  }

  /**
   * Lists suppressed addresses.
   *
   * @param filter what to match
   * @return the suppressions
   */
  public List<Suppression> list(ListSuppressionsRequest filter) {
    return transport.call("GET", "/message-streams/outbound/suppressions" + "/dump", filter.toQuery(), null, Readers.arrayAt("Suppressions", Suppression.class));
  }

  /**
   * Suppresses addresses.
   *
   * @param addresses the addresses
   * @return the outcome per address
   */
  public List<SuppressionResult> create(String... addresses) {
    return create(Arrays.asList(addresses));
  }

  /**
   * Suppresses addresses.
   *
   * @param addresses the addresses
   * @return the outcome per address
   */
  public List<SuppressionResult> create(List<String> addresses) {
    return transport.call("POST", "/message-streams/outbound/suppressions", null, body(addresses), Readers.arrayAt("Suppressions", SuppressionResult.class));
  }

  /**
   * Reactivates suppressed addresses.
   *
   * @param addresses the addresses
   * @return the outcome per address
   */
  public List<SuppressionResult> delete(String... addresses) {
    return delete(Arrays.asList(addresses));
  }

  /**
   * Reactivates suppressed addresses.
   *
   * @param addresses the addresses
   * @return the outcome per address
   */
  public List<SuppressionResult> delete(List<String> addresses) {
    return transport.call("POST", "/message-streams/outbound/suppressions" + "/delete", null, body(addresses), Readers.arrayAt("Suppressions", SuppressionResult.class));
  }

  private static ObjectNode body(List<String> addresses) {
    ObjectNode body = Body.object();
    ArrayNode suppressions = body.putArray("Suppressions");
    addresses.forEach(address -> suppressions.addObject().put("EmailAddress", address));
    return body;
  }

  /**
   * How long hard bounces stay suppressed.
   *
   * @param stream the id in the path
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode settings(String stream) {
    return transport.call("GET", "/message-streams/" + Wire.encode(stream) + "/suppressions/settings", null, null, Readers.unwrapped());
  }

  /**
   * Lift hard bounces after a number of days, or keep them.
   *
   * @param stream the id in the path
   * @param body the body, under the API's names
   * @return the answer of the API, under its own names, with a lone {@code data} unwrapped
   */
  public JsonNode updateSettings(String stream, ObjectNode body) {
    return transport.call("PUT", "/message-streams/" + Wire.encode(stream) + "/suppressions/settings", null, body.deepCopy(), Readers.unwrapped());
  }
}
