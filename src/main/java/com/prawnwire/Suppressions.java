package com.prawnwire;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Arrays;
import java.util.List;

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
}
