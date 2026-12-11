package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** How and when a contact consented. */
public final class Consent extends Result {
  @JsonProperty("source")
  private String source;

  @JsonProperty("at")
  private String at;

  Consent() {}

  /**
   * Where the consent came from.
   *
   * @return where the consent came from
   */
  public String getSource() {
    return source;
  }

  /**
   * The time, as an ISO 8601 string, of the consent.
   *
   * @return the time, as an ISO 8601 string, of the consent
   */
  public String getAt() {
    return at;
  }
}
