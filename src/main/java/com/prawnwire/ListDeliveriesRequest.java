package com.prawnwire;

import java.util.LinkedHashMap;
import java.util.Map;

/** The paging of the delivery log of an agent webhook endpoint. */
public final class ListDeliveriesRequest {
  private final Map<String, String> params;

  private ListDeliveriesRequest(Map<String, String> params) {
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

  /** Builds a {@link ListDeliveriesRequest}. */
  public static final class Builder {
    private final Map<String, String> params = new LinkedHashMap<>();

    private Builder() {}

    /**
     * Sets how many deliveries to return.
     *
     * @param limit how many deliveries to return
     * @return this builder
     */
    public Builder limit(Integer limit) {
      if (limit != null) {
        params.put("limit", String.valueOf(limit));
      }
      return this;
    }

    /**
     * Sets how many deliveries to skip.
     *
     * @param offset how many deliveries to skip
     * @return this builder
     */
    public Builder offset(Integer offset) {
      if (offset != null) {
        params.put("offset", String.valueOf(offset));
      }
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     */
    public ListDeliveriesRequest build() {
      return new ListDeliveriesRequest(new LinkedHashMap<>(params));
    }
  }
}
