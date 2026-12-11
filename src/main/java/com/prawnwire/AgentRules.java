package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** The rules of a mailbox for mail in and mail out. */
public final class AgentRules extends Result {
  @JsonProperty("inbound")
  private RuleList inbound;

  @JsonProperty("outbound")
  private RuleList outbound;

  AgentRules() {}

  /**
   * Rules for incoming mail.
   *
   * @return rules for incoming mail
   */
  public RuleList getInbound() {
    return inbound;
  }

  /**
   * Rules for outgoing mail.
   *
   * @return rules for outgoing mail
   */
  public RuleList getOutbound() {
    return outbound;
  }
}
