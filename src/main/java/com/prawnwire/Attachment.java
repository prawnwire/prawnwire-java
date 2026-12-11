package com.prawnwire;

import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Base64;
import java.util.Objects;

/** A file to send with an email. Build one with {@link #builder()} or {@link #of(String, byte[])}. */
public final class Attachment {
  private final ObjectNode wire;

  private Attachment(ObjectNode wire) {
    this.wire = wire;
  }

  /**
   * An attachment from raw bytes, which the SDK encodes as base64.
   *
   * @param filename the file name
   * @param content the file content
   * @return the attachment
   */
  public static Attachment of(String filename, byte[] content) {
    return builder().filename(filename).content(content).build();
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

  /** Builds an {@link Attachment}. {@code filename} and the content are required. */
  public static final class Builder {
    private final ObjectNode wire = Body.object();

    private Builder() {}

    /**
     * Sets the file name.
     *
     * @param filename the file name
     * @return this builder
     */
    public Builder filename(String filename) {
      Body.put(wire, "Name", filename);
      return this;
    }

    /**
     * Sets the content from raw bytes.
     *
     * @param content the file content
     * @return this builder
     */
    public Builder content(byte[] content) {
      return contentBase64(Base64.getEncoder().encodeToString(Objects.requireNonNull(content, "content")));
    }

    /**
     * Sets the content from text that is already base64, which is sent unchanged.
     *
     * @param base64 the base64 content
     * @return this builder
     */
    public Builder contentBase64(String base64) {
      Body.put(wire, "Content", base64);
      return this;
    }

    /**
     * Sets the media type, for example {@code application/pdf}.
     *
     * @param contentType the media type
     * @return this builder
     */
    public Builder contentType(String contentType) {
      Body.put(wire, "ContentType", contentType);
      return this;
    }

    /**
     * Sets the content id, to show the file inline with {@code cid:}.
     *
     * @param contentId the content id
     * @return this builder
     */
    public Builder contentId(String contentId) {
      Body.put(wire, "ContentID", contentId);
      return this;
    }

    /**
     * Builds the attachment.
     *
     * @return the attachment
     * @throws NullPointerException when the file name or the content is missing
     */
    public Attachment build() {
      Objects.requireNonNull(wire.get("Name"), "filename");
      Objects.requireNonNull(wire.get("Content"), "content");
      return new Attachment(wire.deepCopy());
    }
  }
}
