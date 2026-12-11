package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** A price in one currency. */
public final class Price extends Result {
  @JsonProperty("amount")
  private String amount;

  @JsonProperty("amount_minor")
  private long amountMinor;

  @JsonProperty("currency")
  private String currency;

  Price() {}

  /**
   * The amount as a decimal string.
   *
   * @return the amount as a decimal string
   */
  public String getAmount() {
    return amount;
  }

  /**
   * The amount in minor units (cents, kobo).
   *
   * @return the amount in minor units (cents, kobo)
   */
  public long getAmountMinor() {
    return amountMinor;
  }

  /**
   * The ISO 4217 currency code.
   *
   * @return the ISO 4217 currency code
   */
  public String getCurrency() {
    return currency;
  }
}
