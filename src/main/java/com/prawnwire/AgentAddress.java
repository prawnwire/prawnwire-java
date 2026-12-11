package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** An address on an agent mailbox message. */
public final class AgentAddress extends Result {
  @JsonProperty("name")
  private String name;

  @JsonProperty("address")
  private String address;

  AgentAddress() {}

  /**
   * The display name, or {@code null}.
   *
   * @return the display name, or {@code null}
   */
  public String getName() {
    return name;
  }

  /**
   * The email address.
   *
   * @return the email address
   */
  public String getAddress() {
    return address;
  }
}
