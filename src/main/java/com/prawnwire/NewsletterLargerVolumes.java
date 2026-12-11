package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** What to do above the largest newsletter tier. */
public final class NewsletterLargerVolumes extends Result {
  @JsonProperty("contact_sales")
  private boolean contactSales;

  @JsonProperty("above_contacts")
  private int aboveContacts;

  NewsletterLargerVolumes() {}

  /**
   * Whether larger volumes are sold by contacting sales.
   *
   * @return whether larger volumes are sold by contacting sales
   */
  public boolean isContactSales() {
    return contactSales;
  }

  /**
   * The contact count above which this applies.
   *
   * @return the contact count above which this applies
   */
  public int getAboveContacts() {
    return aboveContacts;
  }
}
