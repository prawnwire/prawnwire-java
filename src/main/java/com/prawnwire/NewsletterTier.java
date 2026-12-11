package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** A newsletter pricing tier. */
public final class NewsletterTier extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("name")
  private String name;

  @JsonProperty("contacts")
  private int contacts;

  @JsonProperty("sends_per_month")
  private int sendsPerMonth;

  @JsonProperty("prices")
  private PlanPrices prices;

  @JsonProperty("annual_months_free")
  private Integer annualMonthsFree;

  NewsletterTier() {}

  /**
   * The tier id.
   *
   * @return the tier id
   */
  public String getId() {
    return id;
  }

  /**
   * The tier name.
   *
   * @return the tier name
   */
  public String getName() {
    return name;
  }

  /**
   * Contacts included.
   *
   * @return contacts included
   */
  public int getContacts() {
    return contacts;
  }

  /**
   * Sends per month included.
   *
   * @return sends per month included
   */
  public int getSendsPerMonth() {
    return sendsPerMonth;
  }

  /**
   * The prices.
   *
   * @return the prices
   */
  public PlanPrices getPrices() {
    return prices;
  }

  /**
   * Months free when paying yearly, or {@code null}.
   *
   * @return months free when paying yearly, or {@code null}
   */
  public Integer getAnnualMonthsFree() {
    return annualMonthsFree;
  }
}
