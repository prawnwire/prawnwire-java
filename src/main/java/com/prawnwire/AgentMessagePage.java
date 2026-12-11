package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** A page of agent mailbox messages. */
public final class AgentMessagePage extends Result {
  @JsonProperty("data")
  private List<AgentMessageSummary> messages;

  @JsonProperty("next_cursor")
  private String nextCursor;

  AgentMessagePage() {}

  /**
   * The messages.
   *
   * @return the messages
   */
  public List<AgentMessageSummary> getMessages() {
    return messages;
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
