package com.prawnwire;

import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;

/** A new agent mailbox. {@code localPart}, {@code domain}, {@code name} and {@code kind} are required. */
public final class CreateAgentMailboxRequest {
  private final ObjectNode wire;

  private CreateAgentMailboxRequest(ObjectNode wire) {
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

  /** Builds a {@link CreateAgentMailboxRequest}. */
  public static final class Builder {
    private final ObjectNode wire = Body.object();

    private Builder() {}

    /**
     * Sets the part of the address before the {@code @}.
     *
     * @param localPart the part of the address before the {@code @}
     * @return this builder
     */
    public Builder localPart(String localPart) {
      Body.put(wire, "local_part", localPart);
      return this;
    }

    /**
     * Sets the domain of the address, one of your verified domains.
     *
     * @param domain the domain of the address, one of your verified domains
     * @return this builder
     */
    public Builder domain(String domain) {
      Body.put(wire, "domain", domain);
      return this;
    }

    /**
     * Sets a name for the mailbox.
     *
     * @param name a name for the mailbox
     * @return this builder
     */
    public Builder name(String name) {
      Body.put(wire, "name", name);
      return this;
    }

    /**
     * Sets either {@code kept} or {@code throwaway}.
     *
     * @param kind either {@code kept} or {@code throwaway}
     * @return this builder
     */
    public Builder kind(String kind) {
      Body.put(wire, "kind", kind);
      return this;
    }

    /**
     * Sets seconds until a throwaway mailbox deletes itself.
     *
     * @param expiresIn seconds until a throwaway mailbox deletes itself
     * @return this builder
     */
    public Builder expiresIn(Integer expiresIn) {
      Body.put(wire, "expires_in", expiresIn);
      return this;
    }

    /**
     * Sets a mailbox key to create with the mailbox.
     *
     * @param mailboxKey a mailbox key to create with the mailbox
     * @return this builder
     */
    public Builder mailboxKey(MailboxKeyRequest mailboxKey) {
      if (mailboxKey != null) {
        wire.set("mailbox_key", mailboxKey.toWire());
      }
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     * @throws NullPointerException when localPart, domain, name, kind is missing
     */
    public CreateAgentMailboxRequest build() {
      Objects.requireNonNull(wire.get("local_part"), "localPart");
      Objects.requireNonNull(wire.get("domain"), "domain");
      Objects.requireNonNull(wire.get("name"), "name");
      Objects.requireNonNull(wire.get("kind"), "kind");
      return new CreateAgentMailboxRequest(wire.deepCopy());
    }
  }
}
