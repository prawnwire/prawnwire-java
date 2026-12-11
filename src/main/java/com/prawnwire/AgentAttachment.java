package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** An attachment of a message. */
public final class AgentAttachment extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("filename")
  private String filename;

  @JsonProperty("content_type")
  private String contentType;

  @JsonProperty("size")
  private long size;

  AgentAttachment() {}

  /**
   * The attachment id.
   *
   * @return the attachment id
   */
  public String getId() {
    return id;
  }

  /**
   * The file name.
   *
   * @return the file name
   */
  public String getFilename() {
    return filename;
  }

  /**
   * The media type.
   *
   * @return the media type
   */
  public String getContentType() {
    return contentType;
  }

  /**
   * The size in bytes.
   *
   * @return the size in bytes
   */
  public long getSize() {
    return size;
  }
}
