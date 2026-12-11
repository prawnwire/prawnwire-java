package com.prawnwire;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

/** The filters of {@code suppressions().list(...)}. Every filter is optional. */
public final class ListSuppressionsRequest {
  private final Map<String, String> params;

  private ListSuppressionsRequest(Map<String, String> params) {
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

  /** Builds a {@link ListSuppressionsRequest}. */
  public static final class Builder {
    private final Map<String, String> params = new LinkedHashMap<>();

    private Builder() {}

    /**
     * Sets the suppression reason to match.
     *
     * @param reason the suppression reason to match
     * @return this builder
     */
    public Builder reason(String reason) {
      if (reason != null) {
        params.put("SuppressionReason", reason);
      }
      return this;
    }

    /**
     * Sets the origin to match.
     *
     * @param origin the origin to match
     * @return this builder
     */
    public Builder origin(String origin) {
      if (origin != null) {
        params.put("Origin", origin);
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
     * Sets the address to look for.
     *
     * @param emailAddress the address to look for
     * @return this builder
     */
    public Builder emailAddress(String emailAddress) {
      if (emailAddress != null) {
        params.put("EmailAddress", emailAddress);
      }
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     */
    public ListSuppressionsRequest build() {
      return new ListSuppressionsRequest(new LinkedHashMap<>(params));
    }
  }
}
