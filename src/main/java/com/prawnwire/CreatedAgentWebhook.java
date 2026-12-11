package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** A new agent webhook endpoint with the secret that signs its deliveries. */
public final class CreatedAgentWebhook extends AgentWebhook {
  @JsonProperty("secret")
  @Redacted
  private String secret;

  CreatedAgentWebhook() {}

  /**
   * The signing secret ({@code whsec_...}). It is in this answer only.
   *
   * @return the signing secret ({@code whsec_...}). It is in this answer only
   */
  public String getSecret() {
    return secret;
  }
}
