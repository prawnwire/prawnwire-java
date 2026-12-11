package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** A new agent mailbox, and the mailbox key if one was asked for. */
public final class CreatedAgentMailbox extends AgentMailbox {
  private MailboxKey mailboxKey;

  private transient boolean mailboxKeyPresent;

  CreatedAgentMailbox() {}

  /**
   * The mailbox key, or {@code null}. Use {@link #hasMailboxKey()} to tell an answer without one from an answer that said {@code null}.
   *
   * @return the mailbox key, or {@code null}. Use {@link #hasMailboxKey()} to tell an answer without one from an answer that said {@code null}
   */
  public MailboxKey getMailboxKey() {
    return mailboxKey;
  }

  @JsonProperty("mailbox_key")
  private void readMailboxKey(MailboxKey key) {
    mailboxKey = key;
    mailboxKeyPresent = true;
  }

  /**
   * Whether the answer had a {@code mailbox_key} member at all, whatever its value.
   *
   * @return {@code false} when the answer left it out
   */
  public boolean hasMailboxKey() {
    return mailboxKeyPresent;
  }
}
