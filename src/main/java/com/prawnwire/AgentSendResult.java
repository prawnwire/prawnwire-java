package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** The answer to sending from an agent mailbox. */
public final class AgentSendResult extends Result {
  @JsonProperty("message_id")
  private String messageId;

  @JsonProperty("thread_key")
  private String threadKey;

  @JsonProperty("to")
  private List<String> to;

  AgentSendResult() {}

  /**
   * The id of the sent message.
   *
   * @return the id of the sent message
   */
  public String getMessageId() {
    return messageId;
  }

  /**
   * The conversation key.
   *
   * @return the conversation key
   */
  public String getThreadKey() {
    return threadKey;
  }

  /**
   * The recipients.
   *
   * @return the recipients
   */
  public List<String> getTo() {
    return to;
  }
}
