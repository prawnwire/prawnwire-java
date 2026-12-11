package com.prawnwire;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

/** The filters of {@code agentMailboxes().messages().list(...)}. Every filter is optional. */
public final class ListAgentMessagesRequest {
  private final Map<String, String> params;

  private ListAgentMessagesRequest(Map<String, String> params) {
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

  /** Builds a {@link ListAgentMessagesRequest}. */
  public static final class Builder {
    private final Map<String, String> params = new LinkedHashMap<>();

    private Builder() {}

    /**
     * Sets the earliest arrival time to match.
     *
     * @param since the earliest arrival time to match
     * @return this builder
     */
    public Builder since(Instant since) {
      if (since != null) {
        params.put("since", Wire.instant(since));
      }
      return this;
    }

    /**
     * Sets the earliest arrival time to match, as ISO 8601 text that is sent unchanged.
     *
     * @param since the earliest arrival time to match
     * @return this builder
     */
    public Builder since(String since) {
      if (since != null) {
        params.put("since", since);
      }
      return this;
    }

    /**
     * Sets a recipient to match.
     *
     * @param to a recipient to match
     * @return this builder
     */
    public Builder to(String to) {
      if (to != null) {
        params.put("to", to);
      }
      return this;
    }

    /**
     * Sets a sender to match.
     *
     * @param from a sender to match
     * @return this builder
     */
    public Builder from(String from) {
      if (from != null) {
        params.put("from", from);
      }
      return this;
    }

    /**
     * Sets text the subject contains.
     *
     * @param subject text the subject contains
     * @return this builder
     */
    public Builder subject(String subject) {
      if (subject != null) {
        params.put("subject", subject);
      }
      return this;
    }

    /**
     * Sets how many messages to return.
     *
     * @param limit how many messages to return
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
    public ListAgentMessagesRequest build() {
      return new ListAgentMessagesRequest(new LinkedHashMap<>(params));
    }
  }
}
