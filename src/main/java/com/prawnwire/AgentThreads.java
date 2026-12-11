package com.prawnwire;

/**
 * The conversations of an agent mailbox. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class AgentThreads {
  private final Transport transport;

  AgentThreads(Transport transport) {
    this.transport = transport;
  }

  /**
   * Lists conversations, newest activity first.
   *
   * @param address the mailbox address
   * @return a page of conversations
   */
  public AgentThreadPage list(String address) {
    return list(address, AgentPageRequest.builder().build());
  }

  /**
   * Lists conversations, newest activity first.
   *
   * @param address the mailbox address
   * @param page which page
   * @return a page of conversations
   */
  public AgentThreadPage list(String address, AgentPageRequest page) {
    return transport.call("GET", "/agent-mailboxes/" + Wire.encode(address) + "/threads", page.toQuery(), null, Readers.object(AgentThreadPage.class));
  }

  /**
   * Gets one conversation with its messages.
   *
   * @param address the mailbox address
   * @param threadId the conversation id
   * @return the conversation
   */
  public AgentThread get(String address, String threadId) {
    return transport.call("GET", "/agent-mailboxes/" + Wire.encode(address) + "/threads" + "/" + Wire.encode(threadId), null, null, Readers.object(AgentThread.class));
  }
}
