package com.prawnwire;

/**
 * The public price list. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class Plans {
  private final Transport transport;

  Plans(Transport transport) {
    this.transport = transport;
  }

  /**
   * Gets the plans and newsletter tiers.
   *
   * @return the price list
   */
  public PlanCatalog list() {
    return transport.call("GET", "/plans", null, null, Readers.object(PlanCatalog.class));
  }
}
