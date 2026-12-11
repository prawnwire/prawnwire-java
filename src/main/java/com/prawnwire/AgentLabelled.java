package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** The answer to changing the labels of a message. */
public final class AgentLabelled extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("labels")
  private List<String> labels;

  AgentLabelled() {}

  /**
   * The message id.
   *
   * @return the message id
   */
  public String getId() {
    return id;
  }

  /**
   * The labels it has now.
   *
   * @return the labels it has now
   */
  public List<String> getLabels() {
    return labels;
  }
}
