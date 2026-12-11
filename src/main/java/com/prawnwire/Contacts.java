package com.prawnwire;

import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.List;

/**
 * Newsletter contacts. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class Contacts {
  private final Transport transport;

  Contacts(Transport transport) {
    this.transport = transport;
  }

  /**
   * Creates a contact, or updates the one with the same email address.
   *
   * @param contact the contact
   * @return whether it was created, and the contact
   */
  public ContactUpsertResult upsert(UpsertContactRequest contact) {
    return transport.call("POST", "/contacts", null, contact.toWire(), Readers.object(ContactUpsertResult.class));
  }

  /**
   * Lists contacts, with no filter.
   *
   * @return a page of contacts
   */
  public ContactPage list() {
    return list(ListContactsRequest.builder().build());
  }

  /**
   * Lists contacts, or looks one up by email.
   *
   * @param filter what to match and which page
   * @return a page of contacts; its total is {@code null} for a lookup by email
   */
  public ContactPage list(ListContactsRequest filter) {
    return transport.call("GET", "/contacts", filter.toQuery(), null, Readers.object(ContactPage.class));
  }

  /**
   * Lists the contacts that most recently subscribed or unsubscribed.
   *
   * @param event {@code subscribed} or {@code unsubscribed}
   * @return the contacts
   */
  public List<Contact> recent(String event) {
    return recent(event, null);
  }

  /**
   * Lists the contacts that most recently subscribed or unsubscribed.
   *
   * @param event {@code subscribed} or {@code unsubscribed}
   * @param limit how many to return, or {@code null} for the default
   * @return the contacts
   */
  public List<Contact> recent(String event, Integer limit) {
    return transport.call("GET", "/contacts/recent", new Query().add("event", event).add("limit", limit), null, Readers.arrayAt("data", Contact.class));
  }

  /**
   * Gets one contact.
   *
   * @param contactId the contact id
   * @return the contact
   */
  public Contact get(String contactId) {
    return transport.call("GET", "/contacts/" + Wire.encode(contactId), null, null, Readers.objectAt("data", Contact.class));
  }

  /**
   * Adds a tag to a contact.
   *
   * @param email the contact's email address
   * @param tag the tag
   * @return the contact
   */
  public Contact addTag(String email, String tag) {
    return transport.call("POST", "/contacts/tags", null, tagBody(email, tag), Readers.objectAt("data", Contact.class));
  }

  /**
   * Removes a tag from a contact.
   *
   * @param email the contact's email address
   * @param tag the tag
   * @return the contact
   */
  public Contact removeTag(String email, String tag) {
    return transport.call("POST", "/contacts/tags/remove", null, tagBody(email, tag), Readers.objectAt("data", Contact.class));
  }

  private static ObjectNode tagBody(String email, String tag) {
    return Body.object().put("email", email).put("tag", tag);
  }
}
