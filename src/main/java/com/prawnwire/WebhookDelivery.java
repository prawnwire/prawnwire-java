package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** One delivery of an event to a webhook endpoint. */
public final class WebhookDelivery extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("event")
  private String event;

  @JsonProperty("status")
  private String status;

  @JsonProperty("attempts")
  private int attempts;

  @JsonProperty("last_status")
  private Integer lastStatus;

  @JsonProperty("last_error")
  private String lastError;

  @JsonProperty("last_attempt_at")
  private String lastAttemptAt;

  @JsonProperty("next_attempt_at")
  private String nextAttemptAt;

  @JsonProperty("delivered_at")
  private String deliveredAt;

  @JsonProperty("created_at")
  private String createdAt;

  WebhookDelivery() {}

  /**
   * The delivery id.
   *
   * @return the delivery id
   */
  public String getId() {
    return id;
  }

  /**
   * The event type.
   *
   * @return the event type
   */
  public String getEvent() {
    return event;
  }

  /**
   * The delivery status. New values may appear.
   *
   * @return the delivery status. New values may appear
   */
  public String getStatus() {
    return status;
  }

  /**
   * How many attempts were made.
   *
   * @return how many attempts were made
   */
  public int getAttempts() {
    return attempts;
  }

  /**
   * The HTTP status of the last attempt, or {@code null}.
   *
   * @return the HTTP status of the last attempt, or {@code null}
   */
  public Integer getLastStatus() {
    return lastStatus;
  }

  /**
   * The error of the last attempt, or {@code null}.
   *
   * @return the error of the last attempt, or {@code null}
   */
  public String getLastError() {
    return lastError;
  }

  /**
   * The time, as an ISO 8601 string, of the last attempt, or {@code null}.
   *
   * @return the time, as an ISO 8601 string, of the last attempt, or {@code null}
   */
  public String getLastAttemptAt() {
    return lastAttemptAt;
  }

  /**
   * The time, as an ISO 8601 string, of the next attempt, or {@code null}.
   *
   * @return the time, as an ISO 8601 string, of the next attempt, or {@code null}
   */
  public String getNextAttemptAt() {
    return nextAttemptAt;
  }

  /**
   * The time, as an ISO 8601 string, of the delivery, or {@code null}.
   *
   * @return the time, as an ISO 8601 string, of the delivery, or {@code null}
   */
  public String getDeliveredAt() {
    return deliveredAt;
  }

  /**
   * The time, as an ISO 8601 string, when the delivery was created.
   *
   * @return the time, as an ISO 8601 string, when the delivery was created
   */
  public String getCreatedAt() {
    return createdAt;
  }
}
