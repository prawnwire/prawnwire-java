package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** An agent mailbox. */
public class AgentMailbox extends Result {
  @JsonProperty("address")
  private String address;

  @JsonProperty("name")
  private String name;

  @JsonProperty("kind")
  private String kind;

  @JsonProperty("status")
  private String status;

  @JsonProperty("paused")
  private boolean paused;

  @JsonProperty("expires_at")
  private String expiresAt;

  @JsonProperty("created_at")
  private String createdAt;

  AgentMailbox() {}

  /**
   * The mailbox address.
   *
   * @return the mailbox address
   */
  public String getAddress() {
    return address;
  }

  /**
   * The mailbox name.
   *
   * @return the mailbox name
   */
  public String getName() {
    return name;
  }

  /**
   * Either {@code kept} or {@code throwaway}.
   *
   * @return either {@code kept} or {@code throwaway}
   */
  public String getKind() {
    return kind;
  }

  /**
   * The status, for example {@code ready}. New values may appear.
   *
   * @return the status, for example {@code ready}. New values may appear
   */
  public String getStatus() {
    return status;
  }

  /**
   * Whether the mailbox is paused.
   *
   * @return whether the mailbox is paused
   */
  public boolean isPaused() {
    return paused;
  }

  /**
   * The time, as an ISO 8601 string, when a throwaway mailbox expires; {@code null} for a kept one.
   *
   * @return the time, as an ISO 8601 string, when a throwaway mailbox expires; {@code null} for a kept one
   */
  public String getExpiresAt() {
    return expiresAt;
  }

  /**
   * The time, as an ISO 8601 string, when the mailbox was created.
   *
   * @return the time, as an ISO 8601 string, when the mailbox was created
   */
  public String getCreatedAt() {
    return createdAt;
  }
}
