package com.prawnwire;

import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * An email to send with a template: the fields of {@link SendEmailRequest} without a subject or a body, plus the template
 * and the values it writes. Set {@code templateId} or {@code templateAlias}.
 */
public final class SendWithTemplateRequest {
  private final ObjectNode wire;

  private SendWithTemplateRequest(ObjectNode wire) {
    this.wire = wire;
  }

  /**
   * Starts a request.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  ObjectNode toWire() {
    return wire.deepCopy();
  }

  /** Builds a {@link SendWithTemplateRequest}. */
  public static final class Builder {
    private final ObjectNode wire = Body.object();

    private Builder() {}

    /**
     * Sets the sender, on one of your verified domains.
     *
     * @param from the sender
     * @return this builder
     */
    public Builder from(String from) {
      Body.put(wire, "From", from);
      return this;
    }

    /**
     * Sets the recipients.
     *
     * @param to the recipients
     * @return this builder
     */
    public Builder to(String... to) {
      return to(Arrays.asList(to));
    }

    /**
     * Sets the recipients.
     *
     * @param to the recipients
     * @return this builder
     */
    public Builder to(List<String> to) {
      Body.put(wire, "To", join(to));
      return this;
    }

    /**
     * Sets the copy recipients.
     *
     * @param cc the recipients
     * @return this builder
     */
    public Builder cc(List<String> cc) {
      Body.put(wire, "Cc", join(cc));
      return this;
    }

    /**
     * Sets the blind copy recipients.
     *
     * @param bcc the recipients
     * @return this builder
     */
    public Builder bcc(List<String> bcc) {
      Body.put(wire, "Bcc", join(bcc));
      return this;
    }

    /**
     * Sets where replies go.
     *
     * @param replyTo the addresses
     * @return this builder
     */
    public Builder replyTo(List<String> replyTo) {
      Body.put(wire, "ReplyTo", join(replyTo));
      return this;
    }

    /**
     * Sets the template by its number.
     *
     * @param templateId the template's number
     * @return this builder
     */
    public Builder templateId(int templateId) {
      wire.put("TemplateId", templateId);
      return this;
    }

    /**
     * Sets the template by its alias.
     *
     * @param templateAlias the template's alias
     * @return this builder
     */
    public Builder templateAlias(String templateAlias) {
      Body.put(wire, "TemplateAlias", templateAlias);
      return this;
    }

    /**
     * Sets the values the template writes. The keys are yours and are sent as written.
     *
     * @param model the values
     * @return this builder
     */
    public Builder templateModel(Map<String, ?> model) {
      wire.set("TemplateModel", Body.of(model));
      return this;
    }

    /**
     * Adds a custom header. Headers keep the order they are added in.
     *
     * @param name the header name
     * @param value its value
     * @return this builder
     */
    public Builder header(String name, String value) {
      Body.array(wire, "Headers").addObject().put("Name", name).put("Value", value);
      return this;
    }

    /**
     * Sets a free-form tag.
     *
     * @param tag the tag
     * @return this builder
     */
    public Builder tag(String tag) {
      Body.put(wire, "Tag", tag);
      return this;
    }

    /**
     * Sets up to 10 fields of your own. The keys are sent as written.
     *
     * @param metadata the fields
     * @return this builder
     */
    public Builder metadata(Map<String, String> metadata) {
      if (metadata != null) {
        wire.set("Metadata", Body.of(metadata));
      }
      return this;
    }

    /**
     * Attaches a file.
     *
     * @param attachment the file
     * @return this builder
     */
    public Builder attachment(Attachment attachment) {
      Body.array(wire, "Attachments").add(attachment.toWire());
      return this;
    }

    /**
     * Sets the stream; templates send on {@code outbound}.
     *
     * @param messageStream the stream
     * @return this builder
     */
    public Builder messageStream(String messageStream) {
      Body.put(wire, "MessageStream", messageStream);
      return this;
    }

    /**
     * Accepted and ignored by the API.
     *
     * @param inlineCss whether to inline CSS
     * @return this builder
     */
    public Builder inlineCss(boolean inlineCss) {
      wire.put("InlineCss", inlineCss);
      return this;
    }

    /**
     * Adds the recipient to your contacts.
     *
     * @param addToContacts whether to add them
     * @return this builder
     */
    public Builder addToContacts(boolean addToContacts) {
      wire.put("AddToContacts", addToContacts);
      return this;
    }

    /**
     * Builds the request.
     *
     * @return the request
     */
    public SendWithTemplateRequest build() {
      Objects.requireNonNull(wire.get("From"), "from");
      Objects.requireNonNull(wire.get("To"), "to");
      Objects.requireNonNull(wire.get("TemplateModel"), "templateModel");
      return new SendWithTemplateRequest(wire.deepCopy());
    }

    private static String join(List<String> recipients) {
      return recipients == null ? null : String.join(", ", recipients);
    }
  }
}
