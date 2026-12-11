package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** The monthly and yearly price of a plan or tier. */
public final class PlanPrices extends Result {
  @JsonProperty("month")
  private Price month;

  @JsonProperty("year")
  private Price year;

  PlanPrices() {}

  /**
   * The monthly price, or {@code null} when there is none.
   *
   * @return the monthly price, or {@code null} when there is none
   */
  public Price getMonth() {
    return month;
  }

  /**
   * The yearly price, or {@code null} when there is none.
   *
   * @return the yearly price, or {@code null} when there is none
   */
  public Price getYear() {
    return year;
  }
}
