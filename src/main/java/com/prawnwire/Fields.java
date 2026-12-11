package com.prawnwire;

import java.util.List;

/**
 * Custom contact fields. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class Fields {
  private final Transport transport;

  Fields(Transport transport) {
    this.transport = transport;
  }

  /**
   * Lists the custom fields.
   *
   * @return the fields
   */
  public List<ContactField> list() {
    return transport.call("GET", "/fields", null, null, Readers.arrayAt("data", ContactField.class));
  }
}
