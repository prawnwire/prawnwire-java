package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** The answer to moving a message. */
public final class AgentMoved extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("folder")
  private String folder;

  AgentMoved() {}

  /**
   * The new message id.
   *
   * @return the new message id
   */
  public String getId() {
    return id;
  }

  /**
   * The folder it is in now.
   *
   * @return the folder it is in now
   */
  public String getFolder() {
    return folder;
  }
}
