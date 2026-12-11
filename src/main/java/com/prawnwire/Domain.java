package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** A sending domain of the organization. */
public final class Domain extends Result {
  @JsonProperty("domain")
  private String domain;

  @JsonProperty("status")
  private String status;

  @JsonProperty("verified_at")
  private String verifiedAt;

  @JsonProperty("created_at")
  private String createdAt;

  Domain() {}

  /**
   * The domain name.
   *
   * @return the domain name
   */
  public String getDomain() {
    return domain;
  }

  /**
   * The verification status, for example {@code verified}. New values may appear.
   *
   * @return the verification status, for example {@code verified}. New values may appear
   */
  public String getStatus() {
    return status;
  }

  /**
   * The time, as an ISO 8601 string, when the domain was verified; {@code null} before that.
   *
   * @return the time, as an ISO 8601 string, when the domain was verified; {@code null} before that
   */
  public String getVerifiedAt() {
    return verifiedAt;
  }

  /**
   * The time, as an ISO 8601 string, when the domain was added.
   *
   * @return the time, as an ISO 8601 string, when the domain was added
   */
  public String getCreatedAt() {
    return createdAt;
  }
}
