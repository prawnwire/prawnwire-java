package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** One message with its bodies and delivery events. */
public final class EmailDetails extends EmailSummary {
  @JsonProperty("TextBody")
  private String textBody;

  @JsonProperty("HtmlBody")
  private String htmlBody;

  @JsonProperty("MessageEvents")
  private List<EmailEvent> events;

  EmailDetails() {}

  /**
   * The plain text body, or {@code null}.
   *
   * @return the plain text body, or {@code null}
   */
  public String getTextBody() {
    return textBody;
  }

  /**
   * The HTML body, or {@code null}.
   *
   * @return the HTML body, or {@code null}
   */
  public String getHtmlBody() {
    return htmlBody;
  }

  /**
   * The delivery events.
   *
   * @return the delivery events
   */
  public List<EmailEvent> getEvents() {
    return events;
  }
}
