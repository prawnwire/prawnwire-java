package com.prawnwire;

import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * A contact to create or update with {@code contacts().upsert(...)}. Only {@code email} is required.
 *
 * <p>A setting you leave out is not sent. {@link Builder#name(String)} with {@code null} is different: it sends
 * an explicit {@code null}, which clears the name.
 */
public final class UpsertContactRequest {
  private final ObjectNode wire;

  private UpsertContactRequest(ObjectNode wire) {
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

  /** Builds an {@link UpsertContactRequest}. */
  public static final class Builder {
    private final ObjectNode wire = Body.object();

    private Builder() {}

    /**
     * Sets the email address, which identifies the contact. Required.
     *
     * @param email the email address
     * @return this builder
     */
    public Builder email(String email) {
      Body.put(wire, "email", email);
      return this;
    }

    /**
     * Sets the name. Calling this with {@code null} sends {@code null}, which clears the name; not calling it
     * leaves the name alone.
     *
     * @param name the name, or {@code null} to clear it
     * @return this builder
     */
    /**
     * Sets your own id for the contact, unique in the organization. Set an email, a user id or both.
     *
     * @param userId the user id
     * @return this builder
     */
    public Builder userId(String userId) {
      Body.put(wire, "user_id", userId);
      return this;
    }

    /**
     * Sets the language tag, such as {@code en} or {@code pt-BR}. {@code null} clears it.
     *
     * @param language the language
     * @return this builder
     */
    public Builder language(String language) {
      if (language == null) {
        wire.putNull("language");
      } else {
        wire.put("language", language);
      }
      return this;
    }

    /**
     * {@code false} keeps a new contact out of the audience, or unsubscribes an existing one.
     *
     * @param subscribed whether the contact is subscribed
     * @return this builder
     */
    public Builder subscribed(boolean subscribed) {
      wire.put("subscribed", subscribed);
      return this;
    }

    public Builder name(String name) {
      if (name == null) {
        wire.putNull("name");
      } else {
        wire.put("name", name);
      }
      return this;
    }

    /**
     * Sets one custom field. A {@code null} value is sent as {@code null}, which clears the field. The value is
     * a string or a number.
     *
     * @param key the field key, sent as it is
     * @param value the value, or {@code null} to clear the field
     * @return this builder
     */
    public Builder field(String key, Object value) {
      Body.object(wire, "fields").set(key, Body.of(value));
      return this;
    }

    /**
     * Sets custom fields. Their keys are sent as they are and a {@code null} value is sent as {@code null}.
     *
     * @param fields the fields by key
     * @return this builder
     */
    public Builder fields(Map<String, ?> fields) {
      fields.forEach(this::field);
      return this;
    }

    /**
     * Sets the tags to put on the contact.
     *
     * @param tags the tags
     * @return this builder
     */
    public Builder tags(String... tags) {
      return tags(Arrays.asList(tags));
    }

    /**
     * Sets the tags to put on the contact.
     *
     * @param tags the tags
     * @return this builder
     */
    public Builder tags(List<String> tags) {
      Body.putStrings(wire, "tags", tags);
      return this;
    }

    /**
     * Sets the lists to put the contact on, by id.
     *
     * @param lists the list ids
     * @return this builder
     */
    public Builder lists(String... lists) {
      return lists(Arrays.asList(lists));
    }

    /**
     * Sets the lists to put the contact on, by id.
     *
     * @param lists the list ids
     * @return this builder
     */
    public Builder lists(List<String> lists) {
      Body.putStrings(wire, "lists", lists);
      return this;
    }

    /**
     * Sets the statement the contact agreed to.
     *
     * @param consentStatement the consent statement
     * @return this builder
     */
    public Builder consentStatement(String consentStatement) {
      Body.put(wire, "consent_statement", consentStatement);
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     * @throws NullPointerException when the email is missing
     */
    public UpsertContactRequest build() {
      Objects.requireNonNull(wire.get("email"), "email");
      return new UpsertContactRequest(wire.deepCopy());
    }
  }
}
