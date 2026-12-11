package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** A page of the delivery log. */
public final class WebhookDeliveryPage extends Result {
  @JsonProperty("data")
  private List<WebhookDelivery> deliveries;

  @JsonProperty("total")
  private int total;

  WebhookDeliveryPage() {}

  /**
   * The deliveries.
   *
   * @return the deliveries
   */
  public List<WebhookDelivery> getDeliveries() {
    return deliveries;
  }

  /**
   * How many deliveries the endpoint has in all.
   *
   * @return how many deliveries the endpoint has in all
   */
  public int getTotal() {
    return total;
  }
}
