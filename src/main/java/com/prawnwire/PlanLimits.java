package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** What a plan includes. A {@code null} limit means unlimited. */
public final class PlanLimits extends Result {
  @JsonProperty("mailboxes")
  private Integer mailboxes;

  @JsonProperty("throwaway_mailboxes")
  private Integer throwawayMailboxes;

  @JsonProperty("domains")
  private Integer domains;

  @JsonProperty("storage_mb")
  private Integer storageMb;

  @JsonProperty("aliases")
  private Integer aliases;

  @JsonProperty("api_emails_per_month")
  private Integer apiEmailsPerMonth;

  @JsonProperty("newsletter_contacts")
  private Integer newsletterContacts;

  @JsonProperty("newsletter_sends_per_month")
  private Integer newsletterSendsPerMonth;

  PlanLimits() {}

  /**
   * Agent mailboxes, or {@code null} for unlimited.
   *
   * @return agent mailboxes, or {@code null} for unlimited
   */
  public Integer getMailboxes() {
    return mailboxes;
  }

  /**
   * Throwaway agent mailboxes.
   *
   * @return throwaway agent mailboxes
   */
  public Integer getThrowawayMailboxes() {
    return throwawayMailboxes;
  }

  /**
   * Domains, or {@code null} for unlimited.
   *
   * @return domains, or {@code null} for unlimited
   */
  public Integer getDomains() {
    return domains;
  }

  /**
   * Storage in megabytes, or {@code null} for unlimited.
   *
   * @return storage in megabytes, or {@code null} for unlimited
   */
  public Integer getStorageMb() {
    return storageMb;
  }

  /**
   * Aliases, or {@code null} for unlimited.
   *
   * @return aliases, or {@code null} for unlimited
   */
  public Integer getAliases() {
    return aliases;
  }

  /**
   * API emails per month, or {@code null} for unlimited.
   *
   * @return aPI emails per month, or {@code null} for unlimited
   */
  public Integer getApiEmailsPerMonth() {
    return apiEmailsPerMonth;
  }

  /**
   * Newsletter contacts, or {@code null} for unlimited.
   *
   * @return newsletter contacts, or {@code null} for unlimited
   */
  public Integer getNewsletterContacts() {
    return newsletterContacts;
  }

  /**
   * Newsletter sends per month, or {@code null} for unlimited.
   *
   * @return newsletter sends per month, or {@code null} for unlimited
   */
  public Integer getNewsletterSendsPerMonth() {
    return newsletterSendsPerMonth;
  }
}
