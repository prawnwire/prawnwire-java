package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** A link found in a message. */
public final class AgentLink extends Result {
  @JsonProperty("url")
  private String url;

  @JsonProperty("text")
  private String text;

  AgentLink() {}

  /**
   * The URL.
   *
   * @return the URL
   */
  public String getUrl() {
    return url;
  }

  /**
   * The link text.
   *
   * @return the link text
   */
  public String getText() {
    return text;
  }
}
