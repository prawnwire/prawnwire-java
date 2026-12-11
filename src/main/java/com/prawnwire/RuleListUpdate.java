package com.prawnwire;

import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Arrays;
import java.util.List;

/** The allow and block list of one side of a mailbox's rules. A list you leave out is not changed. */
public final class RuleListUpdate {
  private final ObjectNode wire;

  private RuleListUpdate(ObjectNode wire) {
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

  /** Builds a {@link RuleListUpdate}. */
  public static final class Builder {
    private final ObjectNode wire = Body.object();

    private Builder() {}

    /**
     * Sets the allowed addresses or domains.
     *
     * @param allow the allowed addresses or domains
     * @return this builder
     */
    public Builder allow(String... allow) {
      return allow(Arrays.asList(allow));
    }

    /**
     * Sets the allowed addresses or domains.
     *
     * @param allow the allowed addresses or domains
     * @return this builder
     */
    public Builder allow(List<String> allow) {
      Body.putStrings(wire, "allow", allow);
      return this;
    }

    /**
     * Sets the blocked addresses or domains.
     *
     * @param block the blocked addresses or domains
     * @return this builder
     */
    public Builder block(String... block) {
      return block(Arrays.asList(block));
    }

    /**
     * Sets the blocked addresses or domains.
     *
     * @param block the blocked addresses or domains
     * @return this builder
     */
    public Builder block(List<String> block) {
      Body.putStrings(wire, "block", block);
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     */
    public RuleListUpdate build() {
      return new RuleListUpdate(wire.deepCopy());
    }
  }
}
