package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** The API key a request was made with. */
public final class ApiKeyInfo extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("name")
  private String name;

  @JsonProperty("prefix")
  private String prefix;

  @JsonProperty("scopes")
  private List<String> scopes;

  @JsonProperty("test")
  private boolean test;

  @JsonProperty("allowed_ips")
  private List<String> allowedIps;

  @JsonProperty("allowed_domains")
  private List<String> allowedDomains;

  ApiKeyInfo() {}

  /**
   * The key id.
   *
   * @return the key id
   */
  public String getId() {
    return id;
  }

  /**
   * The name given to the key.
   *
   * @return the name given to the key
   */
  public String getName() {
    return name;
  }

  /**
   * The visible start of the key.
   *
   * @return the visible start of the key
   */
  public String getPrefix() {
    return prefix;
  }

  /**
   * The scopes the key holds.
   *
   * @return the scopes the key holds
   */
  public List<String> getScopes() {
    return scopes;
  }

  /**
   * Whether this is a test key (it queues nothing).
   *
   * @return whether this is a test key (it queues nothing)
   */
  public boolean isTest() {
    return test;
  }

  /**
   * The IP addresses the key may be used from; empty means any.
   *
   * @return the IP addresses the key may be used from; empty means any
   */
  public List<String> getAllowedIps() {
    return allowedIps;
  }

  /**
   * The sending domains the key is limited to; empty means any.
   *
   * @return the sending domains the key is limited to; empty means any
   */
  public List<String> getAllowedDomains() {
    return allowedDomains;
  }
}
