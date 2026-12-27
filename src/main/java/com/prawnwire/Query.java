package com.prawnwire;

import java.util.Map;

/** A query string under construction. A parameter the caller did not set (a {@code null} value) is left out. */
final class Query {
  private final StringBuilder out = new StringBuilder();

  /** A query of the entries of {@code params}; an entry with a {@code null} value is left out. */
  static Query of(Map<String, ?> params) {
    Query query = new Query();
    if (params != null) {
      params.forEach(query::add);
    }
    return query;
  }

  Query add(String name, Object value) {
    if (value != null) {
      out.append(out.length() == 0 ? "" : "&").append(Wire.encode(name)).append('=').append(Wire.encode(value.toString()));
    }
    return this;
  }

  /** The query without its leading {@code ?}; empty when no parameter was set. */
  @Override
  public String toString() {
    return out.toString();
  }
}
