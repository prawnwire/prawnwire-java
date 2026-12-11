package com.prawnwire;

import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** A new agent webhook endpoint. {@code url} and {@code events} are required. */
public final class CreateAgentWebhookRequest {
  private final ObjectNode wire;

  private CreateAgentWebhookRequest(ObjectNode wire) {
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

  /** Builds a {@link CreateAgentWebhookRequest}. */
  public static final class Builder {
    private final ObjectNode wire = Body.object();

    private Builder() {}

    /**
     * Sets the HTTPS URL that receives the events.
     *
     * @param url the HTTPS URL that receives the events
     * @return this builder
     */
    public Builder url(String url) {
      Body.put(wire, "url", url);
      return this;
    }

    /**
     * Sets the events to receive, such as {@code agent.message.received}.
     *
     * @param events the events to receive, such as {@code agent.message.received}
     * @return this builder
     */
    public Builder events(String... events) {
      return events(Arrays.asList(events));
    }

    /**
     * Sets the events to receive, such as {@code agent.message.received}.
     *
     * @param events the events to receive, such as {@code agent.message.received}
     * @return this builder
     */
    public Builder events(List<String> events) {
      Body.putStrings(wire, "events", events);
      return this;
    }

    /**
     * Sets a description.
     *
     * @param description a description
     * @return this builder
     */
    public Builder description(String description) {
      Body.put(wire, "description", description);
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     * @throws NullPointerException when url, events is missing
     */
    public CreateAgentWebhookRequest build() {
      Objects.requireNonNull(wire.get("url"), "url");
      Objects.requireNonNull(wire.get("events"), "events");
      return new CreateAgentWebhookRequest(wire.deepCopy());
    }
  }
}
