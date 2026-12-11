package com.prawnwire;

import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Arrays;
import java.util.List;

/** The label changes of {@code agentMailboxes().messages().setLabels(...)}. */
public final class SetLabelsRequest {
  private final ObjectNode wire;

  private SetLabelsRequest(ObjectNode wire) {
    this.wire = wire;
  }

  /**
   * Starts a builder.
   *
   * @return a new builder
   */
  public static Builder builder() {
    return new Builder();
  }

  ObjectNode toWire() {
    return wire.deepCopy();
  }

  /** Builds a {@link SetLabelsRequest}. */
  public static final class Builder {
    private final ObjectNode wire = Body.object();

    private Builder() {}

    /**
     * Sets the labels to add.
     *
     * @param add the labels to add
     * @return this builder
     */
    public Builder add(String... add) {
      return add(Arrays.asList(add));
    }

    /**
     * Sets the labels to add.
     *
     * @param add the labels to add
     * @return this builder
     */
    public Builder add(List<String> add) {
      Body.putStrings(wire, "add", add);
      return this;
    }

    /**
     * Sets the labels to remove.
     *
     * @param remove the labels to remove
     * @return this builder
     */
    public Builder remove(String... remove) {
      return remove(Arrays.asList(remove));
    }

    /**
     * Sets the labels to remove.
     *
     * @param remove the labels to remove
     * @return this builder
     */
    public Builder remove(List<String> remove) {
      Body.putStrings(wire, "remove", remove);
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     */
    public SetLabelsRequest build() {
      return new SetLabelsRequest(wire.deepCopy());
    }
  }
}
