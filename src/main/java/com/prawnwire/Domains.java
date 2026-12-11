package com.prawnwire;

import java.util.List;

/**
 * The organization's sending domains. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class Domains {
  private final Transport transport;

  Domains(Transport transport) {
    this.transport = transport;
  }

  /**
   * Lists the domains.
   *
   * @return the domains
   */
  public List<Domain> list() {
    return transport.call("GET", "/domains", null, null, Readers.arrayAt("data", Domain.class));
  }
}
