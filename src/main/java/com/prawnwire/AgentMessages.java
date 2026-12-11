package com.prawnwire;

/**
 * The messages of an agent mailbox. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class AgentMessages {
  private final Transport transport;

  AgentMessages(Transport transport) {
    this.transport = transport;
  }

  /**
   * Lists the messages of Inbox and Junk, newest arrival first.
   *
   * @param address the mailbox address
   * @return a page of messages
   */
  public AgentMessagePage list(String address) {
    return list(address, ListAgentMessagesRequest.builder().build());
  }

  /**
   * Lists the messages of Inbox and Junk, newest arrival first.
   *
   * @param address the mailbox address
   * @param filter what to match and which page
   * @return a page of messages
   */
  public AgentMessagePage list(String address, ListAgentMessagesRequest filter) {
    return transport.call("GET", "/agent-mailboxes/" + Wire.encode(address) + "/messages", filter.toQuery(), null, Readers.object(AgentMessagePage.class));
  }

  /**
   * Gets one message with its bodies, links and attachments.
   *
   * @param address the mailbox address
   * @param id the message id
   * @return the message
   */
  public AgentMessage get(String address, String id) {
    return transport.call("GET", "/agent-mailboxes/" + Wire.encode(address) + "/messages/" + Wire.encode(id), null, null, Readers.object(AgentMessage.class));
  }

  /**
   * Sends a message, or a reply when the request has a message to answer. The API has no idempotency key, so do not retry after a timeout without checking.
   *
   * @param address the mailbox address
   * @param message the message
   * @return the id of the sent message and its conversation
   */
  public AgentSendResult send(String address, SendAgentMessageRequest message) {
    return transport.call("POST", "/agent-mailboxes/" + Wire.encode(address) + "/messages", null, message.toWire(), Readers.object(AgentSendResult.class));
  }

  /**
   * Downloads an attachment.
   *
   * @param address the mailbox address
   * @param id the message id
   * @param attachmentId the attachment id
   * @return the bytes with the type and file name
   */
  public AttachmentDownload downloadAttachment(String address, String id, String attachmentId) {
    return transport.download("/agent-mailboxes/" + Wire.encode(address) + "/messages/" + Wire.encode(id) + "/attachments/" + Wire.encode(attachmentId));
  }

  /**
   * Moves a message to {@code inbox}, {@code archive}, {@code trash} or {@code junk}.
   *
   * @param address the mailbox address
   * @param id the message id
   * @param folder the folder to move it to
   * @return the message id, which changes when a message moves, and its folder
   */
  public AgentMoved move(String address, String id, String folder) {
    return transport.call("POST", "/agent-mailboxes/" + Wire.encode(address) + "/messages/" + Wire.encode(id) + "/move", null, Body.object().put("folder", folder), Readers.object(AgentMoved.class));
  }

  /**
   * Adds and removes labels.
   *
   * @param address the mailbox address
   * @param id the message id
   * @param changes the labels to add and remove
   * @return the labels the message has now
   */
  public AgentLabelled setLabels(String address, String id, SetLabelsRequest changes) {
    return transport.call("POST", "/agent-mailboxes/" + Wire.encode(address) + "/messages/" + Wire.encode(id) + "/labels", null, changes.toWire(), Readers.object(AgentLabelled.class));
  }
}
