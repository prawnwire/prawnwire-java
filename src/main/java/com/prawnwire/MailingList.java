package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** A newsletter list. */
public final class MailingList extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("name")
  private String name;

  @JsonProperty("double_opt_in")
  private boolean doubleOptIn;

  @JsonProperty("member_count")
  private long memberCount;

  @JsonProperty("created_at")
  private String createdAt;

  MailingList() {}

  /**
   * The list id.
   *
   * @return the list id
   */
  public String getId() {
    return id;
  }

  /**
   * The list name.
   *
   * @return the list name
   */
  public String getName() {
    return name;
  }

  /**
   * Whether subscribers must confirm.
   *
   * @return whether subscribers must confirm
   */
  public boolean isDoubleOptIn() {
    return doubleOptIn;
  }

  /**
   * How many contacts are on the list.
   *
   * @return how many contacts are on the list
   */
  public long getMemberCount() {
    return memberCount;
  }

  /**
   * The time, as an ISO 8601 string, when the list was created.
   *
   * @return the time, as an ISO 8601 string, when the list was created
   */
  public String getCreatedAt() {
    return createdAt;
  }
}
