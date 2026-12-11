package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/** A newsletter contact. */
public final class Contact extends Result {
  @JsonProperty("id")
  private String id;

  @JsonProperty("email")
  private String email;

  @JsonProperty("name")
  private String name;

  @JsonProperty("status")
  private String status;

  @JsonProperty("tags")
  private List<String> tags;

  @JsonProperty("fields")
  private Map<String, Object> fields;

  @JsonProperty("lists")
  private List<String> lists;

  @JsonProperty("consent")
  private Consent consent;

  @JsonProperty("created_at")
  private String createdAt;

  @JsonProperty("status_changed_at")
  private String statusChangedAt;

  Contact() {}

  /**
   * The contact id.
   *
   * @return the contact id
   */
  public String getId() {
    return id;
  }

  /**
   * The email address.
   *
   * @return the email address
   */
  public String getEmail() {
    return email;
  }

  /**
   * The name, or {@code null}.
   *
   * @return the name, or {@code null}
   */
  public String getName() {
    return name;
  }

  /**
   * The subscription status. New values may appear.
   *
   * @return the subscription status. New values may appear
   */
  public String getStatus() {
    return status;
  }

  /**
   * The tags on the contact.
   *
   * @return the tags on the contact
   */
  public List<String> getTags() {
    return tags;
  }

  /**
   * The custom field values. Its keys are yours and are never renamed.
   *
   * @return the custom field values. Its keys are yours and are never renamed
   */
  public Map<String, Object> getFields() {
    return fields;
  }

  /**
   * The lists the contact is on, or {@code null} when the answer left it out.
   *
   * @return the lists the contact is on, or {@code null} when the answer left it out
   */
  public List<String> getLists() {
    return lists;
  }

  /**
   * The consent record.
   *
   * @return the consent record
   */
  public Consent getConsent() {
    return consent;
  }

  /**
   * The time, as an ISO 8601 string, when the contact was created.
   *
   * @return the time, as an ISO 8601 string, when the contact was created
   */
  public String getCreatedAt() {
    return createdAt;
  }

  /**
   * The time, as an ISO 8601 string, when the status last changed.
   *
   * @return the time, as an ISO 8601 string, when the status last changed
   */
  public String getStatusChangedAt() {
    return statusChangedAt;
  }
}
