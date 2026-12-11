package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** A page of contacts. */
public final class ContactPage extends Result {
  @JsonProperty("data")
  private List<Contact> contacts;

  @JsonProperty("total")
  private Integer total;

  ContactPage() {}

  /**
   * The contacts.
   *
   * @return the contacts
   */
  public List<Contact> getContacts() {
    return contacts;
  }

  /**
   * How many contacts match in all; {@code null} for a lookup by email.
   *
   * @return how many contacts match in all; {@code null} for a lookup by email
   */
  public Integer getTotal() {
    return total;
  }
}
