package com.prawnwire;

import com.fasterxml.jackson.databind.node.ObjectNode;

/** A mailbox key to create: with a new mailbox, or with {@code agentMailboxes().createKey(...)}. Without any setting it takes the defaults. */
public final class MailboxKeyRequest {
  private final ObjectNode wire;

  private MailboxKeyRequest(ObjectNode wire) {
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

  /** Builds a {@link MailboxKeyRequest}. */
  public static final class Builder {
    private final ObjectNode wire = Body.object();

    private Builder() {}

    /**
     * Sets the access level: {@code read}, {@code draft} or {@code act}.
     *
     * @param access the access level: {@code read}, {@code draft} or {@code act}
     * @return this builder
     */
    public Builder access(String access) {
      Body.put(wire, "access", access);
      return this;
    }

    /**
     * Sets how many days the key lasts.
     *
     * @param days how many days the key lasts
     * @return this builder
     */
    public Builder days(Integer days) {
      Body.put(wire, "days", days);
      return this;
    }

    /**
     * Sets a name for the key.
     *
     * @param name a name for the key
     * @return this builder
     */
    public Builder name(String name) {
      Body.put(wire, "name", name);
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     */
    public MailboxKeyRequest build() {
      return new MailboxKeyRequest(wire.deepCopy());
    }
  }
}
