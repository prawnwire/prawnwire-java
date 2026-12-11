package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/** A delivery event of a message. */
public final class EmailEvent extends Result {
  @JsonProperty("Recipient")
  private String recipient;

  @JsonProperty("Type")
  private String type;

  @JsonProperty("ReceivedAt")
  private String receivedAt;

  private String details;

  EmailEvent() {}

  /**
   * The recipient the event is about.
   *
   * @return the recipient the event is about
   */
  public String getRecipient() {
    return recipient;
  }

  /**
   * The event type, for example {@code Delivered}. New values may appear.
   *
   * @return the event type, for example {@code Delivered}. New values may appear
   */
  public String getType() {
    return type;
  }

  /**
   * The time, as an ISO 8601 string, of the event.
   *
   * @return the time, as an ISO 8601 string, of the event
   */
  public String getReceivedAt() {
    return receivedAt;
  }

  /**
   * The event's summary text, or {@code null}.
   *
   * @return the event's summary text, or {@code null}
   */
  public String getDetails() {
    return details;
  }

  @JsonProperty("Details")
  private void readDetails(JsonNode node) {
    JsonNode summary = node == null ? null : node.get("Summary");
    details = summary != null && summary.isTextual() ? summary.asText() : null;
  }
}
