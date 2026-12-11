package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** The answer to {@code contacts().upsert(...)}. */
public final class ContactUpsertResult extends Result {
  @JsonProperty("created")
  private boolean created;

  @JsonProperty("data")
  private Contact contact;

  ContactUpsertResult() {}

  /**
   * Whether the contact was created, rather than updated.
   *
   * @return whether the contact was created, rather than updated
   */
  public boolean isCreated() {
    return created;
  }

  /**
   * The contact.
   *
   * @return the contact
   */
  public Contact getContact() {
    return contact;
  }
}
