package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** A member of the organization. */
public final class Member extends Result {
  @JsonProperty("email")
  private String email;

  @JsonProperty("name")
  private String name;

  @JsonProperty("role")
  private String role;

  @JsonProperty("joined_at")
  private String joinedAt;

  Member() {}

  /**
   * The member's email address.
   *
   * @return the member's email address
   */
  public String getEmail() {
    return email;
  }

  /**
   * The member's name.
   *
   * @return the member's name
   */
  public String getName() {
    return name;
  }

  /**
   * The member's role. New values may appear.
   *
   * @return the member's role. New values may appear
   */
  public String getRole() {
    return role;
  }

  /**
   * The time, as an ISO 8601 string, when the member joined.
   *
   * @return the time, as an ISO 8601 string, when the member joined
   */
  public String getJoinedAt() {
    return joinedAt;
  }
}
