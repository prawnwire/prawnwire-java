package com.prawnwire;

import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * One email to send with {@code emails().send(...)}, or one message of {@code emails().sendBatch(...)}.
 *
 * <p>A message needs {@code from}, at least one {@code to}, and {@code text}, {@code html} or both. The API
 * takes several addresses as one comma separated text; pass a list and the SDK joins it with {@code ", "}. Put
 * a display name that contains a comma in quotes: {@code "\"Doe, Jane\" <jane@example.org>"}.
 */
public final class SendEmailRequest {
  private final ObjectNode wire;

  private SendEmailRequest(ObjectNode wire) {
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

  /** Builds a {@link SendEmailRequest}. {@code from} and {@code to} are required. */
  public static final class Builder {
    private final ObjectNode wire = Body.object();

    private Builder() {}

    /**
     * Sets the sender, an address on one of your verified domains, such as {@code "Ada <ada@example.com>"}.
     *
     * @param from the sender
     * @return this builder
     */
    public Builder from(String from) {
      Body.put(wire, "From", from);
      return this;
    }

    /**
     * Sets the recipients. One address is sent as given.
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
     * Sets the Cc recipients.
     *
     * @param cc the Cc recipients
     * @return this builder
     */
    public Builder cc(String... cc) {
      return cc(Arrays.asList(cc));
    }

    /**
     * Sets the Cc recipients.
     *
     * @param cc the Cc recipients
     * @return this builder
     */
    public Builder cc(List<String> cc) {
      Body.put(wire, "Cc", join(cc));
      return this;
    }

    /**
     * Sets the Bcc recipients.
     *
     * @param bcc the Bcc recipients
     * @return this builder
     */
    public Builder bcc(String... bcc) {
      return bcc(Arrays.asList(bcc));
    }

    /**
     * Sets the Bcc recipients.
     *
     * @param bcc the Bcc recipients
     * @return this builder
     */
    public Builder bcc(List<String> bcc) {
      Body.put(wire, "Bcc", join(bcc));
      return this;
    }

    /**
     * Sets the Reply-To addresses.
     *
     * @param replyTo the Reply-To addresses
     * @return this builder
     */
    public Builder replyTo(String... replyTo) {
      return replyTo(Arrays.asList(replyTo));
    }

    /**
     * Sets the Reply-To addresses.
     *
     * @param replyTo the Reply-To addresses
     * @return this builder
     */
    public Builder replyTo(List<String> replyTo) {
      Body.put(wire, "ReplyTo", join(replyTo));
      return this;
    }

    /**
     * Sets the subject.
     *
     * @param subject the subject
     * @return this builder
     */
    public Builder subject(String subject) {
      Body.put(wire, "Subject", subject);
      return this;
    }

    /**
     * Sets the HTML body.
     *
     * @param html the HTML body
     * @return this builder
     */
    public Builder html(String html) {
      Body.put(wire, "HtmlBody", html);
      return this;
    }

    /**
     * Sets the plain text body.
     *
     * @param text the plain text body
     * @return this builder
     */
    public Builder text(String text) {
      Body.put(wire, "TextBody", text);
      return this;
    }

    /**
     * Adds a custom header. Headers are sent in the order they are added.
     *
     * @param name the header name
     * @param value the header value
     * @return this builder
     */
    public Builder header(String name, String value) {
      Body.array(wire, "Headers").addObject().put("Name", name).put("Value", value);
      return this;
    }

    /**
     * Adds custom headers, in the map's order.
     *
     * @param headers the headers by name
     * @return this builder
     */
    public Builder headers(Map<String, String> headers) {
      headers.forEach(this::header);
      return this;
    }

    /**
     * Sets the tag to group messages by.
     *
     * @param tag the tag
     * @return this builder
     */
    public Builder tag(String tag) {
      Body.put(wire, "Tag", tag);
      return this;
    }

    /**
     * Sets the metadata to store with the message. Its keys are yours and are sent as they are.
     *
     * @param metadata the metadata
     * @return this builder
     */
    public Builder metadata(Map<String, String> metadata) {
      if (metadata != null) {
        wire.set("Metadata", Body.of(metadata));
      }
      return this;
    }

    /**
     * Adds an attachment.
     *
     * @param attachment the attachment
     * @return this builder
     */
    public Builder attachment(Attachment attachment) {
      Body.array(wire, "Attachments").add(attachment.toWire());
      return this;
    }

    /**
     * Adds attachments.
     *
     * @param attachments the attachments
     * @return this builder
     */
    public Builder attachments(List<Attachment> attachments) {
      attachments.forEach(this::attachment);
      return this;
    }

    /**
     * Asks for open tracking.
     *
     * @param trackOpens whether to track opens
     * @return this builder
     */
    public Builder trackOpens(boolean trackOpens) {
      wire.put("TrackOpens", trackOpens);
      return this;
    }

    /**
     * Sets the message stream: {@code outbound} (the default) or {@code broadcast}.
     *
     * @param messageStream the message stream
     * @return this builder
     */
    public Builder messageStream(String messageStream) {
      Body.put(wire, "MessageStream", messageStream);
      return this;
    }

    /**
     * Builds the message.
     *
     * @return the message
     * @throws NullPointerException when {@code from} or {@code to} is missing
     */
    public SendEmailRequest build() {
      Objects.requireNonNull(wire.get("From"), "from");
      Objects.requireNonNull(wire.get("To"), "to");
      return new SendEmailRequest(wire.deepCopy());
    }

    private static String join(List<String> recipients) {
      return recipients == null ? null : String.join(", ", recipients);
    }
  }
}
