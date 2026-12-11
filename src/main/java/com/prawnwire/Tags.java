package com.prawnwire;

import java.util.List;

/**
 * Contact tags. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class Tags {
  private final Transport transport;

  Tags(Transport transport) {
    this.transport = transport;
  }

  /**
   * Lists the tags with how many contacts carry each.
   *
   * @return the tags
   */
  public List<ContactTag> list() {
    return transport.call("GET", "/tags", null, null, Readers.arrayAt("data", ContactTag.class));
  }
}
