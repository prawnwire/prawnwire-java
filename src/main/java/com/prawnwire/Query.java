package com.prawnwire;

/** A query string under construction. A parameter the caller did not set (a {@code null} value) is left out. */
final class Query {
  private final StringBuilder out = new StringBuilder();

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
