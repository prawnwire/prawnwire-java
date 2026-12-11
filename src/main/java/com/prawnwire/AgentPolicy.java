package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** What an agent mailbox may do. */
public final class AgentPolicy extends Result {
  @JsonProperty("can_send")
  private boolean canSend;

  @JsonProperty("paused")
  private boolean paused;

  @JsonProperty("send_daily_cap")
  private int sendDailyCap;

  @JsonProperty("sent_today")
  private int sentToday;

  @JsonProperty("thread_reply_cap")
  private int threadReplyCap;

  @JsonProperty("reply_to_automated")
  private boolean replyToAutomated;

  @JsonProperty("rules")
  private AgentRules rules;

  AgentPolicy() {}

  /**
   * Whether the mailbox may send.
   *
   * @return whether the mailbox may send
   */
  public boolean canSend() {
    return canSend;
  }

  /**
   * Whether the mailbox is paused.
   *
   * @return whether the mailbox is paused
   */
  public boolean isPaused() {
    return paused;
  }

  /**
   * The most messages it may send a day.
   *
   * @return the most messages it may send a day
   */
  public int getSendDailyCap() {
    return sendDailyCap;
  }

  /**
   * How many it has sent today.
   *
   * @return how many it has sent today
   */
  public int getSentToday() {
    return sentToday;
  }

  /**
   * The most replies it may send in one conversation.
   *
   * @return the most replies it may send in one conversation
   */
  public int getThreadReplyCap() {
    return threadReplyCap;
  }

  /**
   * Whether it may answer automated mail.
   *
   * @return whether it may answer automated mail
   */
  public boolean isReplyToAutomated() {
    return replyToAutomated;
  }

  /**
   * The allow and block lists.
   *
   * @return the allow and block lists
   */
  public AgentRules getRules() {
    return rules;
  }
}
