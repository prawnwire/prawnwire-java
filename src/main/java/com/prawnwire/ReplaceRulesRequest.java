package com.prawnwire;

import com.fasterxml.jackson.databind.node.ObjectNode;

/** The rules to replace with {@code agentMailboxes().replaceRules(...)}. A side you leave out is not changed. */
public final class ReplaceRulesRequest {
  private final ObjectNode wire;

  private ReplaceRulesRequest(ObjectNode wire) {
    this.wire = wire;
  }

  /**
   * Starts a builder.
   *
   * @return a new builder
   */
  public static Builder builder() {
    return new Builder();
  }

  ObjectNode toWire() {
    return wire.deepCopy();
  }

  /** Builds a {@link ReplaceRulesRequest}. */
  public static final class Builder {
    private final ObjectNode wire = Body.object();

    private Builder() {}

    /**
     * Sets the rules for incoming mail.
     *
     * @param inbound the rules for incoming mail
     * @return this builder
     */
    public Builder inbound(RuleListUpdate inbound) {
      if (inbound != null) {
        wire.set("inbound", inbound.toWire());
      }
      return this;
    }

    /**
     * Sets the rules for outgoing mail.
     *
     * @param outbound the rules for outgoing mail
     * @return this builder
     */
    public Builder outbound(RuleListUpdate outbound) {
      if (outbound != null) {
        wire.set("outbound", outbound.toWire());
      }
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     */
    public ReplaceRulesRequest build() {
      return new ReplaceRulesRequest(wire.deepCopy());
    }
  }
}
