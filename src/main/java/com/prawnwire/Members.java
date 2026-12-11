package com.prawnwire;

import java.util.List;

/**
 * The organization's members. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class Members {
  private final Transport transport;

  Members(Transport transport) {
    this.transport = transport;
  }

  /**
   * Lists the members.
   *
   * @return the members
   */
  public List<Member> list() {
    return transport.call("GET", "/members", null, null, Readers.arrayAt("data", Member.class));
  }
}
