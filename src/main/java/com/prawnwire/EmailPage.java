package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** A page of sent messages. */
public final class EmailPage extends Result {
  @JsonProperty("TotalCount")
  private int totalCount;

  @JsonProperty("Messages")
  private List<EmailSummary> messages;

  EmailPage() {}

  /**
   * How many messages match in all.
   *
   * @return how many messages match in all
   */
  public int getTotalCount() {
    return totalCount;
  }

  /**
   * The messages of this page.
   *
   * @return the messages of this page
   */
  public List<EmailSummary> getMessages() {
    return messages;
  }
}
