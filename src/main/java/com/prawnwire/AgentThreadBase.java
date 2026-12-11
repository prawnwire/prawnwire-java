package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** The fields every conversation has. */
public class AgentThreadBase extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("subject")
  private String subject;

  @JsonProperty("participants")
  private List<AgentAddress> participants;

  @JsonProperty("message_count")
  private long messageCount;

  @JsonProperty("last_message_at")
  private String lastMessageAt;

  @JsonProperty("labels")
  private List<String> labels;

  AgentThreadBase() {}

  /**
   * The conversation id.
   *
   * @return the conversation id
   */
  public String getId() {
    return id;
  }

  /**
   * The subject.
   *
   * @return the subject
   */
  public String getSubject() {
    return subject;
  }

  /**
   * Everyone in the conversation.
   *
   * @return everyone in the conversation
   */
  public List<AgentAddress> getParticipants() {
    return participants;
  }

  /**
   * How many messages it has.
   *
   * @return how many messages it has
   */
  public long getMessageCount() {
    return messageCount;
  }

  /**
   * The time, as an ISO 8601 string, of the latest message.
   *
   * @return the time, as an ISO 8601 string, of the latest message
   */
  public String getLastMessageAt() {
    return lastMessageAt;
  }

  /**
   * The labels on the conversation.
   *
   * @return the labels on the conversation
   */
  public List<String> getLabels() {
    return labels;
  }
}
