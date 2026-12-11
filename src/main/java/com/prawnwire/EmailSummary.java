package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/** A sent or queued message as listed. */
public class EmailSummary extends Result {
  @JsonProperty("Tag")
  private String tag;

  @JsonProperty("MessageID")
  private String messageId;

  @JsonProperty("MessageStream")
  private String messageStream;

  @JsonProperty("To")
  private List<EmailRecipient> to;

  @JsonProperty("Cc")
  private List<EmailRecipient> cc;

  @JsonProperty("Bcc")
  private List<EmailRecipient> bcc;

  @JsonProperty("Recipients")
  private List<String> recipients;

  @JsonProperty("ReceivedAt")
  private String receivedAt;

  @JsonProperty("From")
  private String from;

  @JsonProperty("Subject")
  private String subject;

  @JsonProperty("Status")
  private String status;

  @JsonProperty("Attachments")
  private List<String> attachments;

  @JsonProperty("TrackOpens")
  private boolean trackOpens;

  @JsonProperty("TrackLinks")
  private String trackLinks;

  @JsonProperty("Metadata")
  private Map<String, String> metadata;

  @JsonProperty("Sandboxed")
  private boolean sandboxed;

  EmailSummary() {}

  /**
   * The tag the message was sent with.
   *
   * @return the tag the message was sent with
   */
  public String getTag() {
    return tag;
  }

  /**
   * The message id.
   *
   * @return the message id
   */
  public String getMessageId() {
    return messageId;
  }

  /**
   * The message stream.
   *
   * @return the message stream
   */
  public String getMessageStream() {
    return messageStream;
  }

  /**
   * The To recipients.
   *
   * @return the To recipients
   */
  public List<EmailRecipient> getTo() {
    return to;
  }

  /**
   * The Cc recipients.
   *
   * @return the Cc recipients
   */
  public List<EmailRecipient> getCc() {
    return cc;
  }

  /**
   * The Bcc recipients.
   *
   * @return the Bcc recipients
   */
  public List<EmailRecipient> getBcc() {
    return bcc;
  }

  /**
   * Every recipient address.
   *
   * @return every recipient address
   */
  public List<String> getRecipients() {
    return recipients;
  }

  /**
   * The time, as an ISO 8601 string, when the message was received.
   *
   * @return the time, as an ISO 8601 string, when the message was received
   */
  public String getReceivedAt() {
    return receivedAt;
  }

  /**
   * The From address.
   *
   * @return the From address
   */
  public String getFrom() {
    return from;
  }

  /**
   * The subject.
   *
   * @return the subject
   */
  public String getSubject() {
    return subject;
  }

  /**
   * The delivery status. New values may appear.
   *
   * @return the delivery status. New values may appear
   */
  public String getStatus() {
    return status;
  }

  /**
   * The names of the attachments.
   *
   * @return the names of the attachments
   */
  public List<String> getAttachments() {
    return attachments;
  }

  /**
   * Whether open tracking was asked for.
   *
   * @return whether open tracking was asked for
   */
  public boolean isTrackOpens() {
    return trackOpens;
  }

  /**
   * The link tracking setting.
   *
   * @return the link tracking setting
   */
  public String getTrackLinks() {
    return trackLinks;
  }

  /**
   * The metadata the message was sent with. Its keys are yours and are never renamed.
   *
   * @return the metadata the message was sent with. Its keys are yours and are never renamed
   */
  public Map<String, String> getMetadata() {
    return metadata;
  }

  /**
   * Whether the message was sent with a test key.
   *
   * @return whether the message was sent with a test key
   */
  public boolean isSandboxed() {
    return sandboxed;
  }
}
