package com.prawnwire;

import com.fasterxml.jackson.annotation.JsonProperty;

/** A custom contact field. */
public final class ContactField extends Result {
  @JsonProperty("key")
  private String key;

  @JsonProperty("label")
  private String label;

  @JsonProperty("type")
  private String type;

  ContactField() {}

  /**
   * The field key.
   *
   * @return the field key
   */
  public String getKey() {
    return key;
  }

  /**
   * The label.
   *
   * @return the label
   */
  public String getLabel() {
    return label;
  }

  /**
   * The field type. New values may appear.
   *
   * @return the field type. New values may appear
   */
  public String getType() {
    return type;
  }
}
