package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** An agent webhook endpoint. */
public class AgentWebhook extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("url")
  private String url;

  @JsonProperty("description")
  private String description;

  @JsonProperty("events")
  private List<String> events;

  @JsonProperty("mailboxes")
  private String mailboxes;

  @JsonProperty("enabled")
  private boolean enabled;

  @JsonProperty("disabled_reason")
  private String disabledReason;

  @JsonProperty("secret_hint")
  private String secretHint;

  @JsonProperty("created_at")
  private String createdAt;

  AgentWebhook() {}

  /**
   * The endpoint id.
   *
   * @return the endpoint id
   */
  public String getId() {
    return id;
  }

  /**
   * The URL that receives events.
   *
   * @return the URL that receives events
   */
  public String getUrl() {
    return url;
  }

  /**
   * The description, or {@code null}.
   *
   * @return the description, or {@code null}
   */
  public String getDescription() {
    return description;
  }

  /**
   * The events it receives. New values may appear.
   *
   * @return the events it receives. New values may appear
   */
  public List<String> getEvents() {
    return events;
  }

  /**
   * Which mailboxes it covers.
   *
   * @return which mailboxes it covers
   */
  public String getMailboxes() {
    return mailboxes;
  }

  /**
   * Whether the endpoint is enabled.
   *
   * @return whether the endpoint is enabled
   */
  public boolean isEnabled() {
    return enabled;
  }

  /**
   * Why it was disabled, or {@code null}.
   *
   * @return why it was disabled, or {@code null}
   */
  public String getDisabledReason() {
    return disabledReason;
  }

  /**
   * The end of the secret, to tell endpoints apart.
   *
   * @return the end of the secret, to tell endpoints apart
   */
  public String getSecretHint() {
    return secretHint;
  }

  /**
   * The time, as an ISO 8601 string, when the endpoint was created.
   *
   * @return the time, as an ISO 8601 string, when the endpoint was created
   */
  public String getCreatedAt() {
    return createdAt;
  }
}
