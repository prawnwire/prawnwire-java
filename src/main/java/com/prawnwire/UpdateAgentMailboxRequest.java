package com.prawnwire;

import com.fasterxml.jackson.databind.node.ObjectNode;

/** The changes of {@code agentMailboxes().update(...)}. A setting you leave out is not changed. */
public final class UpdateAgentMailboxRequest {
  private final ObjectNode wire;

  private UpdateAgentMailboxRequest(ObjectNode wire) {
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

  /** Builds a {@link UpdateAgentMailboxRequest}. */
  public static final class Builder {
    private final ObjectNode wire = Body.object();

    private Builder() {}

    /**
     * Sets the new name.
     *
     * @param name the new name
     * @return this builder
     */
    public Builder name(String name) {
      Body.put(wire, "name", name);
      return this;
    }

    /**
     * Sets the new expiry of a throwaway mailbox, in seconds from now.
     *
     * @param expiresIn the new expiry of a throwaway mailbox, in seconds from now
     * @return this builder
     */
    public Builder expiresIn(Integer expiresIn) {
      Body.put(wire, "expires_in", expiresIn);
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     */
    public UpdateAgentMailboxRequest build() {
      return new UpdateAgentMailboxRequest(wire.deepCopy());
    }
  }
}
