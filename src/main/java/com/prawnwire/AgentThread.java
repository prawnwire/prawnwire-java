package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** One conversation with its messages. */
public final class AgentThread extends AgentThreadBase {
  @JsonProperty("messages")
  private List<AgentMessageSummary> messages;

  AgentThread() {}

  /**
   * The messages in the conversation.
   *
   * @return the messages in the conversation
   */
  public List<AgentMessageSummary> getMessages() {
    return messages;
  }
}
