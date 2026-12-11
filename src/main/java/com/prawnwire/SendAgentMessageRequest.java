package com.prawnwire;

import com.fasterxml.jackson.databind.node.ObjectNode;

/**
 * A message to send from a kept agent mailbox. A new message needs recipients; a reply sets
 * {@link Builder#replyToMessageId(String)}.
 */
public final class SendAgentMessageRequest {
  private final ObjectNode wire;

  private SendAgentMessageRequest(ObjectNode wire) {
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

  /** Builds a {@link SendAgentMessageRequest}. */
  public static final class Builder {
    private final ObjectNode wire = Body.object();

    private Builder() {}

    /**
     * Adds To recipients by address.
     *
     * @param addresses the email addresses
     * @return this builder
     */
    public Builder to(String... addresses) {
      return add("to", addresses);
    }

    /**
     * Adds To recipients, some perhaps with a display name.
     *
     * @param recipients the recipients
     * @return this builder
     */
    public Builder to(AgentRecipient... recipients) {
      return add("to", recipients);
    }

    /**
     * Adds Cc recipients by address.
     *
     * @param addresses the email addresses
     * @return this builder
     */
    public Builder cc(String... addresses) {
      return add("cc", addresses);
    }

    /**
     * Adds Cc recipients, some perhaps with a display name.
     *
     * @param recipients the recipients
     * @return this builder
     */
    public Builder cc(AgentRecipient... recipients) {
      return add("cc", recipients);
    }

    /**
     * Adds Bcc recipients by address.
     *
     * @param addresses the email addresses
     * @return this builder
     */
    public Builder bcc(String... addresses) {
      return add("bcc", addresses);
    }

    /**
     * Adds Bcc recipients, some perhaps with a display name.
     *
     * @param recipients the recipients
     * @return this builder
     */
    public Builder bcc(AgentRecipient... recipients) {
      return add("bcc", recipients);
    }

    /**
     * Sets the subject.
     *
     * @param subject the subject
     * @return this builder
     */
    public Builder subject(String subject) {
      Body.put(wire, "subject", subject);
      return this;
    }

    /**
     * Sets the plain text body.
     *
     * @param text the plain text body
     * @return this builder
     */
    public Builder text(String text) {
      Body.put(wire, "text", text);
      return this;
    }

    /**
     * Sets the HTML body.
     *
     * @param html the HTML body
     * @return this builder
     */
    public Builder html(String html) {
      Body.put(wire, "html", html);
      return this;
    }

    /**
     * Makes this a reply in the conversation of a message. This is the API's {@code reply_to}; it is not a
     * Reply-To header.
     *
     * @param messageId the id of the message to answer
     * @return this builder
     */
    public Builder replyToMessageId(String messageId) {
      Body.put(wire, "reply_to", messageId);
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     */
    public SendAgentMessageRequest build() {
      return new SendAgentMessageRequest(wire.deepCopy());
    }

    private Builder add(String name, String[] addresses) {
      for (String address : addresses) {
        Body.array(wire, name).add(address);
      }
      return this;
    }

    private Builder add(String name, AgentRecipient[] recipients) {
      for (AgentRecipient recipient : recipients) {
        Body.array(wire, name).add(recipient.toWire());
      }
      return this;
    }
  }
}
