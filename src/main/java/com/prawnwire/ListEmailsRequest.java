package com.prawnwire;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

/** The filters of {@code emails().list(...)}. Every filter is optional. */
public final class ListEmailsRequest {
  private final Map<String, String> params;

  private ListEmailsRequest(Map<String, String> params) {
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

  /** Builds a {@link ListEmailsRequest}. */
  public static final class Builder {
    private final Map<String, String> params = new LinkedHashMap<>();

    private Builder() {}

    /**
     * Sets how many messages to return.
     *
     * @param count how many messages to return
     * @return this builder
     */
    public Builder count(Integer count) {
      if (count != null) {
        params.put("count", String.valueOf(count));
      }
      return this;
    }

    /**
     * Sets how many messages to skip.
     *
     * @param offset how many messages to skip
     * @return this builder
     */
    public Builder offset(Integer offset) {
      if (offset != null) {
        params.put("offset", String.valueOf(offset));
      }
      return this;
    }

    /**
     * Sets the delivery status to match.
     *
     * @param status the delivery status to match
     * @return this builder
     */
    public Builder status(String status) {
      if (status != null) {
        params.put("status", status);
      }
      return this;
    }

    /**
     * Sets a recipient address to match.
     *
     * @param recipient a recipient address to match
     * @return this builder
     */
    public Builder recipient(String recipient) {
      if (recipient != null) {
        params.put("recipient", recipient);
      }
      return this;
    }

    /**
     * Sets a sender address to match.
     *
     * @param fromEmail a sender address to match
     * @return this builder
     */
    public Builder fromEmail(String fromEmail) {
      if (fromEmail != null) {
        params.put("fromemail", fromEmail);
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
     * Sets the earliest time to match.
     *
     * @param fromDate the earliest time to match
     * @return this builder
     */
    public Builder fromDate(Instant fromDate) {
      if (fromDate != null) {
        params.put("fromdate", Wire.instant(fromDate));
      }
      return this;
    }

    /**
     * Sets the earliest time to match, as ISO 8601 text that is sent unchanged.
     *
     * @param fromDate the earliest time to match
     * @return this builder
     */
    public Builder fromDate(String fromDate) {
      if (fromDate != null) {
        params.put("fromdate", fromDate);
      }
      return this;
    }

    /**
     * Sets the latest time to match.
     *
     * @param toDate the latest time to match
     * @return this builder
     */
    public Builder toDate(Instant toDate) {
      if (toDate != null) {
        params.put("todate", Wire.instant(toDate));
      }
      return this;
    }

    /**
     * Sets the latest time to match, as ISO 8601 text that is sent unchanged.
     *
     * @param toDate the latest time to match
     * @return this builder
     */
    public Builder toDate(String toDate) {
      if (toDate != null) {
        params.put("todate", toDate);
      }
      return this;
    }

    /**
     * Sets the message stream to match: {@code outbound} or {@code broadcast}.
     *
     * @param messageStream the message stream to match: {@code outbound} or {@code broadcast}
     * @return this builder
     */
    public Builder messageStream(String messageStream) {
      if (messageStream != null) {
        params.put("messagestream", messageStream);
      }
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     */
    public ListEmailsRequest build() {
      return new ListEmailsRequest(new LinkedHashMap<>(params));
    }
  }
}
