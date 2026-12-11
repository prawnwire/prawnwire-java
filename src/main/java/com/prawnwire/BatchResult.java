package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** The outcome of one message of a batch. A refused message does not throw; check {@link #isOk()}. */
public final class BatchResult extends SendResult {
  BatchResult() {}

  /**
   * Whether the message was accepted.
   *
   * @return {@code true} when {@link #getErrorCode()} is 0
   */
  public boolean isOk() {
    return getErrorCode() == 0;
  }
}
