package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** A contact event hook. Its {@link #getSecret() secret} is in the answer to the create call only. */
public final class Hook extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("event")
  private String event;

  @JsonProperty("target_url")
  private String targetUrl;

  @JsonProperty("created_at")
  private String createdAt;

  @JsonProperty("secret")
  @Redacted
  private String secret;

  Hook() {}

  /**
   * The hook id.
   *
   * @return the hook id
   */
  public String getId() {
    return id;
  }

  /**
   * The contact event the hook fires on.
   *
   * @return the contact event the hook fires on
   */
  public String getEvent() {
    return event;
  }

  /**
   * The URL that receives the event.
   *
   * @return the URL that receives the event
   */
  public String getTargetUrl() {
    return targetUrl;
  }

  /**
   * The time, as an ISO 8601 string, when the hook was created.
   *
   * @return the time, as an ISO 8601 string, when the hook was created
   */
  public String getCreatedAt() {
    return createdAt;
  }

  /**
   * The secret that signs the deliveries. Keep it safe; it is never shown again.
   *
   * @return the secret that signs the deliveries. Keep it safe; it is never shown again
   */
  public String getSecret() {
    return secret;
  }
}
