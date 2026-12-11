package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** A page of conversations. */
public final class AgentThreadPage extends Result {
  @JsonProperty("data")
  private List<AgentThreadSummary> threads;

  @JsonProperty("next_cursor")
  private String nextCursor;

  AgentThreadPage() {}

  /**
   * The conversations.
   *
   * @return the conversations
   */
  public List<AgentThreadSummary> getThreads() {
    return threads;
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
