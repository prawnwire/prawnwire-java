package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** A message of an agent mailbox as listed. */
public class AgentMessageSummary extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("thread_id")
  private String threadId;

  @JsonProperty("folder")
  private String folder;

  @JsonProperty("from")
  private List<AgentAddress> from;

  @JsonProperty("to")
  private List<AgentAddress> to;

  @JsonProperty("subject")
  private String subject;

  @JsonProperty("date")
  private String date;

  @JsonProperty("received_at")
  private String receivedAt;

  @JsonProperty("snippet")
  private String snippet;

  @JsonProperty("labels")
  private List<String> labels;

  AgentMessageSummary() {}

  /**
   * The message id. It changes when the message is moved.
   *
   * @return the message id. It changes when the message is moved
   */
  public String getId() {
    return id;
  }

  /**
   * The conversation id, or {@code null}.
   *
   * @return the conversation id, or {@code null}
   */
  public String getThreadId() {
    return threadId;
  }

  /**
   * The folder. New values may appear.
   *
   * @return the folder. New values may appear
   */
  public String getFolder() {
    return folder;
  }

  /**
   * The senders.
   *
   * @return the senders
   */
  public List<AgentAddress> getFrom() {
    return from;
  }

  /**
   * The To recipients.
   *
   * @return the To recipients
   */
  public List<AgentAddress> getTo() {
    return to;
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
   * The time, as an ISO 8601 string, of the Date header.
   *
   * @return the time, as an ISO 8601 string, of the Date header
   */
  public String getDate() {
    return date;
  }

  /**
   * The time, as an ISO 8601 string, when the message arrived.
   *
   * @return the time, as an ISO 8601 string, when the message arrived
   */
  public String getReceivedAt() {
    return receivedAt;
  }

  /**
   * The start of the text.
   *
   * @return the start of the text
   */
  public String getSnippet() {
    return snippet;
  }

  /**
   * The labels on the message.
   *
   * @return the labels on the message
   */
  public List<String> getLabels() {
    return labels;
  }
}
