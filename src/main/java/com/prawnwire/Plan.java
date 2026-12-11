package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** A plan from the public price list. */
public final class Plan extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("name")
  private String name;

  @JsonProperty("description")
  private String description;

  @JsonProperty("is_default")
  private boolean isDefault;

  @JsonProperty("contact_sales")
  private boolean contactSales;

  @JsonProperty("prices")
  private PlanPrices prices;

  @JsonProperty("annual_months_free")
  private Integer annualMonthsFree;

  @JsonProperty("limits")
  private PlanLimits limits;

  Plan() {}

  /**
   * The plan id.
   *
   * @return the plan id
   */
  public String getId() {
    return id;
  }

  /**
   * The plan name.
   *
   * @return the plan name
   */
  public String getName() {
    return name;
  }

  /**
   * A short description, or {@code null}.
   *
   * @return a short description, or {@code null}
   */
  public String getDescription() {
    return description;
  }

  /**
   * Whether new organizations start on this plan.
   *
   * @return whether new organizations start on this plan
   */
  public boolean isDefault() {
    return isDefault;
  }

  /**
   * Whether this plan is sold by contacting sales.
   *
   * @return whether this plan is sold by contacting sales
   */
  public boolean isContactSales() {
    return contactSales;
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

  /**
   * What the plan includes.
   *
   * @return what the plan includes
   */
  public PlanLimits getLimits() {
    return limits;
  }
}
