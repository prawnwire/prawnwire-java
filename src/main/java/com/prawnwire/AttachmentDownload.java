package com.prawnwire;

/** The bytes of an attachment, with the type and file name the mailbox kept. */
public final class AttachmentDownload {
  private final byte[] content;
  private final String contentType;
  private final String filename;

  AttachmentDownload(byte[] content, String contentType, String filename) {
    this.content = content;
    this.contentType = contentType;
    this.filename = filename;
  }

  /**
   * The raw bytes.
   *
   * @return the attachment content (not a copy; do not modify it)
   */
  public byte[] getContent() {
    return content;
  }

  /**
   * The media type the API sent.
   *
   * @return the {@code Content-Type} header, or {@code null} when there was none
   */
  public String getContentType() {
    return contentType;
  }

  /**
   * The file name the API sent.
   *
   * @return the name from {@code Content-Disposition}, or {@code null} when there was none
   */
  public String getFilename() {
    return filename;
  }

  @Override
  public String toString() {
    return "AttachmentDownload{content=" + content.length + " bytes, contentType=" + contentType + ", filename=" + filename + "}";
  }
}
