package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.TextNode;

/** A recipient of a message sent from an agent mailbox: an address, or an address with a display name. */
public final class AgentRecipient {
  private final JsonNode wire;

  private AgentRecipient(JsonNode wire) {
    this.wire = wire;
  }

  /**
   * A recipient by address only, sent as plain text.
   *
   * @param address the email address
   * @return the recipient
   */
  public static AgentRecipient of(String address) {
    return new AgentRecipient(TextNode.valueOf(address));
  }

  /**
   * A recipient with a display name, sent as an object. A {@code null} name is sent as {@code null}.
   *
   * @param name the display name, or {@code null}
   * @param address the email address
   * @return the recipient
   */
  public static AgentRecipient named(String name, String address) {
    ObjectNode node = Body.object();
    if (name == null) {
      node.putNull("name");
    } else {
      node.put("name", name);
    }
    node.put("address", address);
    return new AgentRecipient(node);
  }

  JsonNode toWire() {
    return wire;
  }
}
