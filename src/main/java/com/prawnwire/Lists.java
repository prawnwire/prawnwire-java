package com.prawnwire;

import java.util.List;

/**
 * Newsletter lists. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class Lists {
  private final Transport transport;

  Lists(Transport transport) {
    this.transport = transport;
  }

  /**
   * Lists the newsletter lists.
   *
   * @return the lists
   */
  public List<MailingList> list() {
    return transport.call("GET", "/lists", null, null, Readers.arrayAt("data", MailingList.class));
  }
}
