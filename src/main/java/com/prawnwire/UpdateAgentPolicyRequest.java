package com.prawnwire;

import com.fasterxml.jackson.databind.node.ObjectNode;

/** The changes of {@code agentMailboxes().updatePolicy(...)}. A setting you leave out is not changed. */
public final class UpdateAgentPolicyRequest {
  private final ObjectNode wire;

  private UpdateAgentPolicyRequest(ObjectNode wire) {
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

  /** Builds a {@link UpdateAgentPolicyRequest}. */
  public static final class Builder {
    private final ObjectNode wire = Body.object();

    private Builder() {}

    /**
     * Sets the most messages the mailbox may send a day.
     *
     * @param sendDailyCap the most messages the mailbox may send a day
     * @return this builder
     */
    public Builder sendDailyCap(Integer sendDailyCap) {
      Body.put(wire, "send_daily_cap", sendDailyCap);
      return this;
    }

    /**
     * Sets the most replies the mailbox may send in one conversation.
     *
     * @param threadReplyCap the most replies the mailbox may send in one conversation
     * @return this builder
     */
    public Builder threadReplyCap(Integer threadReplyCap) {
      Body.put(wire, "thread_reply_cap", threadReplyCap);
      return this;
    }

    /**
     * Sets whether the mailbox may answer automated mail.
     *
     * @param replyToAutomated whether the mailbox may answer automated mail
     * @return this builder
     */
    public Builder replyToAutomated(Boolean replyToAutomated) {
      Body.put(wire, "reply_to_automated", replyToAutomated);
      return this;
    }

    /**
     * Sets whether the mailbox is paused.
     *
     * @param paused whether the mailbox is paused
     * @return this builder
     */
    public Builder paused(Boolean paused) {
      Body.put(wire, "paused", paused);
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     */
    public UpdateAgentPolicyRequest build() {
      return new UpdateAgentPolicyRequest(wire.deepCopy());
    }
  }
}
