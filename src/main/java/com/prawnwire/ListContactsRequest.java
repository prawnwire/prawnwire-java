package com.prawnwire;

import java.util.LinkedHashMap;
import java.util.Map;

/** The filters of {@code contacts().list(...)}. Every filter is optional. */
public final class ListContactsRequest {
  private final Map<String, String> params;

  private ListContactsRequest(Map<String, String> params) {
    this.params = params;
  }

  /**
   * Starts a builder.
   *
   * @return a new builder
   */
  public static Builder builder() {
    return new Builder();
  }

  Query toQuery() {
    Query query = new Query();
    params.forEach(query::add);
    return query;
  }

  /** Builds a {@link ListContactsRequest}. */
  public static final class Builder {
    private final Map<String, String> params = new LinkedHashMap<>();

    private Builder() {}

    /**
     * Sets an address to look up; the page then has no total.
     *
     * @param email an address to look up; the page then has no total
     * @return this builder
     */
    public Builder email(String email) {
      if (email != null) {
        params.put("email", email);
      }
      return this;
    }

    /**
     * Sets how many contacts to return.
     *
     * @param limit how many contacts to return
     * @return this builder
     */
    /**
     * Looks one contact up by your own id, like {@link #email(String)}.
     *
     * @param userId the user id
     * @return this builder
     */
    public Builder userId(String userId) {
      if (userId != null) {
        params.put("user_id", userId);
      }
      return this;
    }

    public Builder limit(Integer limit) {
      if (limit != null) {
        params.put("limit", String.valueOf(limit));
      }
      return this;
    }

    /**
     * Sets how many contacts to skip.
     *
     * @param offset how many contacts to skip
     * @return this builder
     */
    public Builder offset(Integer offset) {
      if (offset != null) {
        params.put("offset", String.valueOf(offset));
      }
      return this;
    }

    /**
     * Sets the status to match.
     *
     * @param status the status to match
     * @return this builder
     */
    public Builder status(String status) {
      if (status != null) {
        params.put("status", status);
      }
      return this;
    }

    /**
     * Sets the tag to match.
     *
     * @param tag the tag to match
     * @return this builder
     */
    public Builder tag(String tag) {
      if (tag != null) {
        params.put("tag", tag);
      }
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     */
    public ListContactsRequest build() {
      return new ListContactsRequest(new LinkedHashMap<>(params));
    }
  }
}
