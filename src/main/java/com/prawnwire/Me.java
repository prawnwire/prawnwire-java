package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** The organization and the API key you are authenticated as. */
public final class Me extends Result {
  @JsonProperty("org")
  private Org org;

  @JsonProperty("key")
  private ApiKeyInfo key;

  Me() {}

  /**
   * The organization.
   *
   * @return the organization
   */
  public Org getOrg() {
    return org;
  }

  /**
   * The API key.
   *
   * @return the API key
   */
  public ApiKeyInfo getKey() {
    return key;
  }
}
