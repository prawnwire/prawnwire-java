package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** A conversation as listed. */
public final class AgentThreadSummary extends AgentThreadBase {
  @JsonProperty("snippet")
  private String snippet;

  AgentThreadSummary() {}

  /**
   * The start of the latest text.
   *
   * @return the start of the latest text
   */
  public String getSnippet() {
    return snippet;
  }
}
