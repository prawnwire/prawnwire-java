package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** A tag and how many contacts carry it. */
public final class ContactTag extends Result {
  @JsonProperty("tag")
  private String tag;

  @JsonProperty("count")
  private long count;

  ContactTag() {}

  /**
   * The tag.
   *
   * @return the tag
   */
  public String getTag() {
    return tag;
  }

  /**
   * How many contacts carry it.
   *
   * @return how many contacts carry it
   */
  public long getCount() {
    return count;
  }
}
