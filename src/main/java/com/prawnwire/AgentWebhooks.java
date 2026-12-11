package com.prawnwire;

import java.util.List;

/**
 * Agent webhook endpoints. Verify what they send with {@link Webhooks#verifySignature(String, String, String)}. Every method throws {@link PrawnwireException} when the call fails.
 */
public final class AgentWebhooks {
  private final Transport transport;

  AgentWebhooks(Transport transport) {
    this.transport = transport;
  }

  /**
   * Adds an endpoint. Its signing secret is in this answer only.
   *
   * @param endpoint the endpoint to add
   * @return the endpoint with its secret
   */
  public CreatedAgentWebhook create(CreateAgentWebhookRequest endpoint) {
    return transport.call("POST", "/agent-webhooks", null, endpoint.toWire(), Readers.object(CreatedAgentWebhook.class));
  }

  /**
   * Lists the endpoints the key may see.
   *
   * @return the endpoints
   */
  public List<AgentWebhook> list() {
    return transport.call("GET", "/agent-webhooks", null, null, Readers.arrayAt("data", AgentWebhook.class));
  }

  /**
   * Gets one endpoint.
   *
   * @param id the endpoint id
   * @return the endpoint
   */
  public AgentWebhook get(String id) {
    return transport.call("GET", "/agent-webhooks/" + Wire.encode(id), null, null, Readers.object(AgentWebhook.class));
  }

  /**
   * Deletes an endpoint with its log.
   *
   * @param id the endpoint id
   */
  public void delete(String id) {
    transport.call("DELETE", "/agent-webhooks/" + Wire.encode(id), null, null, Readers.nothing());
  }

  /**
   * Gets the delivery log of an endpoint.
   *
   * @param id the endpoint id
   * @return a page of deliveries
   */
  public WebhookDeliveryPage deliveries(String id) {
    return deliveries(id, ListDeliveriesRequest.builder().build());
  }

  /**
   * Gets the delivery log of an endpoint.
   *
   * @param id the endpoint id
   * @param page which page
   * @return a page of deliveries
   */
  public WebhookDeliveryPage deliveries(String id, ListDeliveriesRequest page) {
    return transport.call("GET", "/agent-webhooks/" + Wire.encode(id) + "/deliveries", page.toQuery(), null, Readers.object(WebhookDeliveryPage.class));
  }

  /**
   * Queues a {@code webhook.test} delivery.
   *
   * @param id the endpoint id
   * @return the delivery
   */
  public WebhookDelivery test(String id) {
    return transport.call("POST", "/agent-webhooks/" + Wire.encode(id) + "/test", null, null, Readers.object(WebhookDelivery.class));
  }

  /**
   * Delivers an event again.
   *
   * @param id the endpoint id
   * @param deliveryId the delivery to send again
   * @return the new delivery
   */
  public WebhookDelivery resend(String id, String deliveryId) {
    return transport.call("POST", "/agent-webhooks/" + Wire.encode(id) + "/deliveries/" + Wire.encode(deliveryId) + "/resend", null, null, Readers.object(WebhookDelivery.class));
  }
}
