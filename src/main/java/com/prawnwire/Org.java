package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** The organization an API key belongs to. */
public final class Org extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("name")
  private String name;

  @JsonProperty("slug")
  private String slug;

  Org() {}

  /**
   * The organization id.
   *
   * @return the organization id
   */
  public String getId() {
    return id;
  }

  /**
   * The organization name.
   *
   * @return the organization name
   */
  public String getName() {
    return name;
  }

  /**
   * The organization slug.
   *
   * @return the organization slug
   */
  public String getSlug() {
    return slug;
  }
}
