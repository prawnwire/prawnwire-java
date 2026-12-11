package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** A page of agent mailboxes. */
public final class AgentMailboxPage extends Result {
  @JsonProperty("data")
  private List<AgentMailbox> mailboxes;

  @JsonProperty("next_cursor")
  private String nextCursor;

  AgentMailboxPage() {}

  /**
   * The mailboxes.
   *
   * @return the mailboxes
   */
  public List<AgentMailbox> getMailboxes() {
    return mailboxes;
  }

  /**
   * The cursor for the next page, or {@code null} on the last one.
   *
   * @return the cursor for the next page, or {@code null} on the last one
   */
  public String getNextCursor() {
    return nextCursor;
  }
}
