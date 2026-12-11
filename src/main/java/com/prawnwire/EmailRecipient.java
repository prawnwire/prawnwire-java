package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** An address on a sent message. */
public final class EmailRecipient extends Result {
  @JsonProperty("Email")
  private String email;

  @JsonProperty("Name")
  private String name;

  EmailRecipient() {}

  /**
   * The address.
   *
   * @return the address
   */
  public String getEmail() {
    return email;
  }

  /**
   * The display name, or {@code null}.
   *
   * @return the display name, or {@code null}
   */
  public String getName() {
    return name;
  }
}
