package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** One message of an agent mailbox with its bodies. */
public final class AgentMessage extends AgentMessageSummary {
  @JsonProperty("cc")
  private List<AgentAddress> cc;

  @JsonProperty("text")
  private String text;

  @JsonProperty("html")
  private String html;

  @JsonProperty("links")
  private List<AgentLink> links;

  @JsonProperty("attachments")
  private List<AgentAttachment> attachments;

  AgentMessage() {}

  /**
   * The Cc recipients.
   *
   * @return the Cc recipients
   */
  public List<AgentAddress> getCc() {
    return cc;
  }

  /**
   * The plain text body, or {@code null}.
   *
   * @return the plain text body, or {@code null}
   */
  public String getText() {
    return text;
  }

  /**
   * The HTML body, or {@code null}.
   *
   * @return the HTML body, or {@code null}
   */
  public String getHtml() {
    return html;
  }

  /**
   * The links found in the message.
   *
   * @return the links found in the message
   */
  public List<AgentLink> getLinks() {
    return links;
  }

  /**
   * The attachments.
   *
   * @return the attachments
   */
  public List<AgentAttachment> getAttachments() {
    return attachments;
  }
}
