package com.prawnwire;

import java.util.LinkedHashMap;
import java.util.Map;

/** The paging of a list of agent mailboxes or conversations. */
public final class AgentPageRequest {
  private final Map<String, String> params;

  private AgentPageRequest(Map<String, String> params) {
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

  /** Builds a {@link AgentPageRequest}. */
  public static final class Builder {
    private final Map<String, String> params = new LinkedHashMap<>();

    private Builder() {}

    /**
     * Sets how many items to return.
     *
     * @param limit how many items to return
     * @return this builder
     */
    public Builder limit(Integer limit) {
      if (limit != null) {
        params.put("limit", String.valueOf(limit));
      }
      return this;
    }

    /**
     * Sets the cursor of the page to fetch, from the previous page.
     *
     * @param cursor the cursor of the page to fetch, from the previous page
     * @return this builder
     */
    public Builder cursor(String cursor) {
      if (cursor != null) {
        params.put("cursor", cursor);
      }
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     */
    public AgentPageRequest build() {
      return new AgentPageRequest(new LinkedHashMap<>(params));
    }
  }
}
