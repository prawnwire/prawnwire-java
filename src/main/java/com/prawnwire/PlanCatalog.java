package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** The public price list: plans and newsletter tiers. */
public final class PlanCatalog extends Result {
  @JsonProperty("data")
  private List<Plan> plans;

  @JsonProperty("newsletter_tiers")
  private List<NewsletterTier> newsletterTiers;

  @JsonProperty("newsletter_larger_volumes")
  private NewsletterLargerVolumes newsletterLargerVolumes;

  PlanCatalog() {}

  /**
   * The plans.
   *
   * @return the plans
   */
  public List<Plan> getPlans() {
    return plans;
  }

  /**
   * The newsletter tiers.
   *
   * @return the newsletter tiers
   */
  public List<NewsletterTier> getNewsletterTiers() {
    return newsletterTiers;
  }

  /**
   * What applies above the largest tier.
   *
   * @return what applies above the largest tier
   */
  public NewsletterLargerVolumes getNewsletterLargerVolumes() {
    return newsletterLargerVolumes;
  }
}
