package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** The outcome for one recipient of a broadcast send. */
public final class RecipientResult extends Result {
  @JsonProperty("To")
  private String to;

  @JsonProperty("ErrorCode")
  private int errorCode;

  @JsonProperty("Message")
  private String message;

  @JsonProperty("MessageID")
  private String messageId;

  @JsonProperty("SubmittedAt")
  private String submittedAt;

  RecipientResult() {}

  /**
   * The recipient address.
   *
   * @return the recipient address
   */
  public String getTo() {
    return to;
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
   * The message id, or {@code null} when this recipient was not accepted.
   *
   * @return the message id, or {@code null} when this recipient was not accepted
   */
  public String getMessageId() {
    return messageId;
  }

  /**
   * The time, as an ISO 8601 string, when the message was accepted, or {@code null}.
   *
   * @return the time, as an ISO 8601 string, when the message was accepted, or {@code null}
   */
  public String getSubmittedAt() {
    return submittedAt;
  }
}
