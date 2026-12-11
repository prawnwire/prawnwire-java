package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** The outcome for one address of a suppression change. */
public final class SuppressionResult extends Result {
  @JsonProperty("EmailAddress")
  private String emailAddress;

  @JsonProperty("Status")
  private String status;

  @JsonProperty("Message")
  private String message;

  SuppressionResult() {}

  /**
   * The address.
   *
   * @return the address
   */
  public String getEmailAddress() {
    return emailAddress;
  }

  /**
   * The outcome. New values may appear.
   *
   * @return the outcome. New values may appear
   */
  public String getStatus() {
    return status;
  }

  /**
   * A human readable note, or {@code null}.
   *
   * @return a human readable note, or {@code null}
   */
  public String getMessage() {
    return message;
  }
}
