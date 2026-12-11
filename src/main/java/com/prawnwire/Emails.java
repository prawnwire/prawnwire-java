package com.prawnwire;

import com.fasterxml.jackson.databind.node.ArrayNode;
import java.util.List;

/**
 * Sending email and reading what was sent. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class Emails {
  private final Transport transport;

  Emails(Transport transport) {
    this.transport = transport;
  }

  /**
   * Sends one email. A refusal (domain not verified, allowance spent, all recipients suppressed) throws.
   *
   * @param message the email
   * @return the accepted message, or for a broadcast the outcome per recipient
   */
  public SendResult send(SendEmailRequest message) {
    return transport.call("POST", "/email", null, message.toWire(), Readers.object(SendResult.class));
  }

  /**
   * Sends up to 500 emails in one request. A message the API refuses does not throw: check {@link BatchResult#isOk()} of its entry. The call throws only when the whole request fails.
   *
   * @param messages the emails
   * @return one result per message, in order
   */
  public List<BatchResult> sendBatch(List<SendEmailRequest> messages) {
    ArrayNode body = Transport.MAPPER.createArrayNode();
    messages.forEach(message -> body.add(message.toWire()));
    return transport.call("POST", "/email/batch", null, body, Readers.array(BatchResult.class));
  }

  /**
   * Lists sent and queued messages, newest first, with no filter.
   *
   * @return a page of messages
   */
  public EmailPage list() {
    return list(ListEmailsRequest.builder().build());
  }

  /**
   * Lists sent and queued messages.
   *
   * @param filter what to match and which page
   * @return a page of messages
   */
  public EmailPage list(ListEmailsRequest filter) {
    return transport.call("GET", "/messages/outbound", filter.toQuery(), null, Readers.object(EmailPage.class));
  }

  /**
   * Gets one message with its bodies and delivery events. A missing message is an error with code {@code 701}.
   *
   * @param id the message id
   * @return the message
   */
  public EmailDetails get(String id) {
    return transport.call("GET", "/messages/outbound/" + Wire.encode(id) + "/details", null, null, Readers.object(EmailDetails.class));
  }
}
