package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** An allow list and a block list of addresses or domains. */
public final class RuleList extends Result {
  @JsonProperty("allow")
  private List<String> allow;

  @JsonProperty("block")
  private List<String> block;

  RuleList() {}

  /**
   * The allowed entries.
   *
   * @return the allowed entries
   */
  public List<String> getAllow() {
    return allow;
  }

  /**
   * The blocked entries.
   *
   * @return the blocked entries
   */
  public List<String> getBlock() {
    return block;
  }
}
