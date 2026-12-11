package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** A mailbox key. Its {@link #getKey() key} is shown once. */
public final class MailboxKey extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("key")
  @Redacted
  private String key;

  @JsonProperty("access")
  private String access;

  @JsonProperty("expires_at")
  private String expiresAt;

  MailboxKey() {}

  /**
   * The key id.
   *
   * @return the key id
   */
  public String getId() {
    return id;
  }

  /**
   * The key itself ({@code pwmk_...}). Keep it safe; it is never shown again.
   *
   * @return the key itself ({@code pwmk_...}). Keep it safe; it is never shown again
   */
  public String getKey() {
    return key;
  }

  /**
   * The access level: {@code read}, {@code draft} or {@code act}.
   *
   * @return the access level: {@code read}, {@code draft} or {@code act}
   */
  public String getAccess() {
    return access;
  }

  /**
   * The time, as an ISO 8601 string, when the key expires.
   *
   * @return the time, as an ISO 8601 string, when the key expires
   */
  public String getExpiresAt() {
    return expiresAt;
  }
}
