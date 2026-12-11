package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** An address the organization will not send to. */
public final class Suppression extends Result {
  @JsonProperty("EmailAddress")
  private String emailAddress;

  @JsonProperty("SuppressionReason")
  private String suppressionReason;

  @JsonProperty("Origin")
  private String origin;

  @JsonProperty("CreatedAt")
  private String createdAt;

  Suppression() {}

  /**
   * The address.
   *
   * @return the address
   */
  public String getEmailAddress() {
    return emailAddress;
  }

  /**
   * Why it is suppressed. New values may appear.
   *
   * @return why it is suppressed. New values may appear
   */
  public String getSuppressionReason() {
    return suppressionReason;
  }

  /**
   * Who suppressed it. New values may appear.
   *
   * @return who suppressed it. New values may appear
   */
  public String getOrigin() {
    return origin;
  }

  /**
   * The time, as an ISO 8601 string, when it was suppressed.
   *
   * @return the time, as an ISO 8601 string, when it was suppressed
   */
  public String getCreatedAt() {
    return createdAt;
  }
}
