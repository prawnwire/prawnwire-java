package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** The answer to a send. A broadcast also has {@link #getMessageStream()} and {@link #getRecipientResults()}. */
public class SendResult extends Result {
  @JsonProperty("To")
  private String to;

  @JsonProperty("SubmittedAt")
  private String submittedAt;

  @JsonProperty("MessageID")
  private String messageId;

  @JsonProperty("ErrorCode")
  private int errorCode;

  @JsonProperty("Message")
  private String message;

  @JsonProperty("MessageStream")
  private String messageStream;

  @JsonProperty("RecipientResults")
  private List<RecipientResult> recipientResults;

  SendResult() {}

  /**
   * The recipients, as sent.
   *
   * @return the recipients, as sent
   */
  public String getTo() {
    return to;
  }

  /**
   * The time, as an ISO 8601 string, when the message was accepted, or {@code null}.
   *
   * @return the time, as an ISO 8601 string, when the message was accepted, or {@code null}
   */
  public String getSubmittedAt() {
    return submittedAt;
  }

  /**
   * The message id, or {@code null} when not accepted.
   *
   * @return the message id, or {@code null} when not accepted
   */
  public String getMessageId() {
    return messageId;
  }

  /**
   * The result code; 0 means accepted.
   *
   * @return the result code; 0 means accepted
   */
  public int getErrorCode() {
    return errorCode;
  }

  /**
   * A human readable result.
   *
   * @return a human readable result
   */
  public String getMessage() {
    return message;
  }

  /**
   * The stream of a broadcast send, or {@code null}.
   *
   * @return the stream of a broadcast send, or {@code null}
   */
  public String getMessageStream() {
    return messageStream;
  }

  /**
   * The outcome per recipient of a broadcast, or {@code null}.
   *
   * @return the outcome per recipient of a broadcast, or {@code null}
   */
  public List<RecipientResult> getRecipientResults() {
    return recipientResults;
  }
}
