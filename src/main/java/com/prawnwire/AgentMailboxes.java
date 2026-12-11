package com.prawnwire;

/**
 * Agent mailboxes: addresses an AI agent or a test runner owns. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class AgentMailboxes {
  private final Transport transport;

  AgentMailboxes(Transport transport) {
    this.transport = transport;
  }

  /**
   * Creates a kept or throwaway mailbox, with a mailbox key if asked. The answer is 201 when it is ready and 202 while it is still being created; both succeed.
   *
   * @param mailbox the mailbox to create
   * @return the mailbox, and its mailbox key when the answer had one
   */
  public CreatedAgentMailbox create(CreateAgentMailboxRequest mailbox) {
    return transport.call("POST", "/agent-mailboxes", null, mailbox.toWire(), Readers.object(CreatedAgentMailbox.class));
  }

  /**
   * Lists the mailboxes the key may use.
   *
   * @return a page of mailboxes
   */
  public AgentMailboxPage list() {
    return list(AgentPageRequest.builder().build());
  }

  /**
   * Lists the mailboxes the key may use.
   *
   * @param page which page
   * @return a page of mailboxes
   */
  public AgentMailboxPage list(AgentPageRequest page) {
    return transport.call("GET", "/agent-mailboxes", page.toQuery(), null, Readers.object(AgentMailboxPage.class));
  }

  /**
   * Gets one mailbox.
   *
   * @param address the mailbox address
   * @return the mailbox
   */
  public AgentMailbox get(String address) {
    return transport.call("GET", "/agent-mailboxes/" + Wire.encode(address), null, null, Readers.object(AgentMailbox.class));
  }

  /**
   * Renames a mailbox, or moves the expiry of a throwaway one.
   *
   * @param address the mailbox address
   * @param changes what to change
   * @return the mailbox
   */
  public AgentMailbox update(String address, UpdateAgentMailboxRequest changes) {
    return transport.call("PATCH", "/agent-mailboxes/" + Wire.encode(address), null, changes.toWire(), Readers.object(AgentMailbox.class));
  }

  /**
   * Queues the deletion of a mailbox. Its keys stop at once.
   *
   * @param address the mailbox address
   * @return the mailbox, now being deleted
   */
  public AgentMailbox delete(String address) {
    return transport.call("DELETE", "/agent-mailboxes/" + Wire.encode(address), null, null, Readers.object(AgentMailbox.class));
  }

  /**
   * Creates a mailbox key with the defaults. The key is in this answer only.
   *
   * @param address the mailbox address
   * @return the key
   */
  public MailboxKey createKey(String address) {
    return createKey(address, MailboxKeyRequest.builder().build());
  }

  /**
   * Creates a mailbox key. The key is in this answer only.
   *
   * @param address the mailbox address
   * @param key the key to create
   * @return the key
   */
  public MailboxKey createKey(String address, MailboxKeyRequest key) {
    return transport.call("POST", "/agent-mailboxes/" + Wire.encode(address) + "/keys", null, key.toWire(), Readers.object(MailboxKey.class));
  }

  /**
   * Gets the caps, the pause switch and the allow and block lists of a mailbox.
   *
   * @param address the mailbox address
   * @return the policy
   */
  public AgentPolicy getPolicy(String address) {
    return transport.call("GET", "/agent-mailboxes/" + Wire.encode(address) + "/policy", null, null, Readers.object(AgentPolicy.class));
  }

  /**
   * Changes the caps, the loop guard setting or the pause switch of a mailbox.
   *
   * @param address the mailbox address
   * @param changes what to change
   * @return the policy
   */
  public AgentPolicy updatePolicy(String address, UpdateAgentPolicyRequest changes) {
    return transport.call("PATCH", "/agent-mailboxes/" + Wire.encode(address) + "/policy", null, changes.toWire(), Readers.object(AgentPolicy.class));
  }

  /**
   * Replaces the allow and block lists you pass.
   *
   * @param address the mailbox address
   * @param rules the new lists
   * @return the policy
   */
  public AgentPolicy replaceRules(String address, ReplaceRulesRequest rules) {
    return transport.call("PUT", "/agent-mailboxes/" + Wire.encode(address) + "/rules", null, rules.toWire(), Readers.object(AgentPolicy.class));
  }

  /**
   * The messages of a mailbox.
   *
   * @return the message operations
   */
  public AgentMessages messages() {
    return new AgentMessages(transport);
  }

  /**
   * The conversations of a mailbox.
   *
   * @return the conversation operations
   */
  public AgentThreads threads() {
    return new AgentThreads(transport);
  }
}
