package com.prawnwire;

/**
 * Contact event hooks. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class Hooks {
  private final Transport transport;

  Hooks(Transport transport) {
    this.transport = transport;
  }

  /**
   * Creates a hook. Its secret is in this answer only.
   *
   * @param event the contact event to fire on, such as {@code subscribed}
   * @param targetUrl the URL that receives the event
   * @return the hook
   */
  public Hook create(String event, String targetUrl) {
    return transport.call("POST", "/hooks", null, Body.object().put("event", event).put("target_url", targetUrl), Readers.objectAt("data", Hook.class));
  }

  /**
   * Deletes a hook.
   *
   * @param hookId the hook id
   */
  public void delete(String hookId) {
    transport.call("DELETE", "/hooks/" + Wire.encode(hookId), null, null, Readers.nothing());
  }
}
