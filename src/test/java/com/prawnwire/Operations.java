package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Maps the neutral operation names and inputs of {@code cases.json} onto the Java API: each case calls the same
 * public methods and builders a user would.
 */
final class Operations {
  private Operations() {}

  /** Calls the operation. The value is what the SDK returned, or {@code null} for an operation with no result. */
  static Object call(Prawnwire client, String operation, JsonNode in) {
    switch (operation) {
      case "me":
        return client.me();
      case "domains.list":
        return client.domains().list();
      case "members.list":
        return client.members().list();
      case "plans.list":
        return client.plans().list();
      case "emails.send":
        return client.emails().send(message(in));
      case "emails.sendBatch":
        {
          List<SendEmailRequest> messages = new ArrayList<>();
          in.get("messages").forEach(m -> messages.add(message(m)));
          return client.emails().sendBatch(messages);
        }
      case "emails.list":
        {
          ListEmailsRequest.Builder b = ListEmailsRequest.builder();
          integer(in, "count", b::count);
          integer(in, "offset", b::offset);
          text(in, "status", b::status);
          text(in, "recipient", b::recipient);
          text(in, "fromEmail", b::fromEmail);
          text(in, "tag", b::tag);
          text(in, "subject", b::subject);
          date(in, "fromDate", b::fromDate, b::fromDate);
          date(in, "toDate", b::toDate, b::toDate);
          text(in, "messageStream", b::messageStream);
          return client.emails().list(b.build());
        }
      case "emails.get":
        return client.emails().get(in.get("id").asText());
      case "suppressions.list":
        {
          ListSuppressionsRequest.Builder b = ListSuppressionsRequest.builder();
          text(in, "reason", b::reason);
          text(in, "origin", b::origin);
          date(in, "fromDate", b::fromDate, b::fromDate);
          date(in, "toDate", b::toDate, b::toDate);
          text(in, "emailAddress", b::emailAddress);
          return client.suppressions().list(b.build());
        }
      case "suppressions.create":
        return client.suppressions().create(strings(in.get("addresses")));
      case "suppressions.delete":
        return client.suppressions().delete(strings(in.get("addresses")));
      case "contacts.upsert":
        return client.contacts().upsert(contact(in));
      case "contacts.list":
        {
          ListContactsRequest.Builder b = ListContactsRequest.builder();
          text(in, "email", b::email);
          text(in, "userId", b::userId);
          integer(in, "limit", b::limit);
          integer(in, "offset", b::offset);
          text(in, "status", b::status);
          text(in, "tag", b::tag);
          return client.contacts().list(b.build());
        }
      case "contacts.recent":
        return client.contacts().recent(in.get("event").asText(), in.has("limit") ? in.get("limit").asInt() : null);
      case "contacts.get":
        return client.contacts().get(in.get("contactId").asText());
      case "contacts.addTag":
        return in.has("userId")
            ? client.contacts().addTagByUserId(in.get("userId").asText(), in.get("tag").asText())
            : client.contacts().addTag(in.get("email").asText(), in.get("tag").asText());
      case "contacts.removeTag":
        return in.has("userId")
            ? client.contacts().removeTagByUserId(in.get("userId").asText(), in.get("tag").asText())
            : client.contacts().removeTag(in.get("email").asText(), in.get("tag").asText());
      case "emails.sendWithTemplate":
        return client.emails().sendWithTemplate(templateMessage(in));
      case "emails.sendBatchWithTemplates":
        {
          List<SendWithTemplateRequest> messages = new ArrayList<>();
          in.get("messages").forEach(m -> messages.add(templateMessage(m)));
          return client.emails().sendBatchWithTemplates(messages);
        }
      case "lists.list":
        return client.lists().list();
      case "fields.list":
        return client.fields().list();
      case "tags.list":
        return client.tags().list();
      case "hooks.create":
        return client.hooks().create(in.get("event").asText(), in.get("targetUrl").asText());
      case "hooks.delete":
        client.hooks().delete(in.get("hookId").asText());
        return null;
      case "agentMailboxes.create":
        {
          CreateAgentMailboxRequest.Builder b = CreateAgentMailboxRequest.builder();
          text(in, "localPart", b::localPart);
          text(in, "domain", b::domain);
          text(in, "name", b::name);
          text(in, "kind", b::kind);
          integer(in, "expiresIn", b::expiresIn);
          if (in.has("mailboxKey")) {
            b.mailboxKey(mailboxKey(in.get("mailboxKey")));
          }
          return client.agentMailboxes().create(b.build());
        }
      case "agentMailboxes.list":
        return client.agentMailboxes().list(page(in));
      case "agentMailboxes.get":
        return client.agentMailboxes().get(address(in));
      case "agentMailboxes.delete":
        return client.agentMailboxes().delete(address(in));
      case "agentMailboxes.update":
        {
          UpdateAgentMailboxRequest.Builder b = UpdateAgentMailboxRequest.builder();
          JsonNode changes = in.get("changes");
          text(changes, "name", b::name);
          integer(changes, "expiresIn", b::expiresIn);
          return client.agentMailboxes().update(address(in), b.build());
        }
      case "agentMailboxes.createKey":
        return in.has("options")
            ? client.agentMailboxes().createKey(address(in), mailboxKey(in.get("options")))
            : client.agentMailboxes().createKey(address(in));
      case "agentMailboxes.getPolicy":
        return client.agentMailboxes().getPolicy(address(in));
      case "agentMailboxes.updatePolicy":
        {
          UpdateAgentPolicyRequest.Builder b = UpdateAgentPolicyRequest.builder();
          JsonNode changes = in.get("changes");
          integer(changes, "sendDailyCap", b::sendDailyCap);
          integer(changes, "threadReplyCap", b::threadReplyCap);
          bool(changes, "replyToAutomated", b::replyToAutomated);
          bool(changes, "paused", b::paused);
          return client.agentMailboxes().updatePolicy(address(in), b.build());
        }
      case "agentMailboxes.replaceRules":
        {
          ReplaceRulesRequest.Builder b = ReplaceRulesRequest.builder();
          JsonNode rules = in.get("rules");
          if (rules.has("inbound")) {
            b.inbound(ruleList(rules.get("inbound")));
          }
          if (rules.has("outbound")) {
            b.outbound(ruleList(rules.get("outbound")));
          }
          return client.agentMailboxes().replaceRules(address(in), b.build());
        }
      case "agentMailboxes.messages.list":
        {
          ListAgentMessagesRequest.Builder b = ListAgentMessagesRequest.builder();
          date(in, "since", b::since, b::since);
          text(in, "to", b::to);
          text(in, "from", b::from);
          text(in, "subject", b::subject);
          integer(in, "limit", b::limit);
          text(in, "cursor", b::cursor);
          return client.agentMailboxes().messages().list(address(in), b.build());
        }
      case "agentMailboxes.messages.get":
        return client.agentMailboxes().messages().get(address(in), in.get("id").asText());
      case "agentMailboxes.messages.send":
        {
          SendAgentMessageRequest.Builder b = SendAgentMessageRequest.builder();
          if (in.has("to")) {
            b.to(recipients(in.get("to")));
          }
          if (in.has("cc")) {
            b.cc(recipients(in.get("cc")));
          }
          if (in.has("bcc")) {
            b.bcc(recipients(in.get("bcc")));
          }
          text(in, "subject", b::subject);
          text(in, "text", b::text);
          text(in, "html", b::html);
          text(in, "replyToMessageId", b::replyToMessageId);
          return client.agentMailboxes().messages().send(address(in), b.build());
        }
      case "agentMailboxes.messages.downloadAttachment":
        return client.agentMailboxes().messages().downloadAttachment(address(in), in.get("id").asText(), in.get("attachmentId").asText());
      case "agentMailboxes.messages.move":
        return client.agentMailboxes().messages().move(address(in), in.get("id").asText(), in.get("folder").asText());
      case "agentMailboxes.messages.setLabels":
        {
          SetLabelsRequest.Builder b = SetLabelsRequest.builder();
          JsonNode changes = in.get("changes");
          list(changes, "add", b::add);
          list(changes, "remove", b::remove);
          return client.agentMailboxes().messages().setLabels(address(in), in.get("id").asText(), b.build());
        }
      case "agentMailboxes.threads.list":
        return client.agentMailboxes().threads().list(address(in), page(in));
      case "agentMailboxes.threads.get":
        return client.agentMailboxes().threads().get(address(in), in.get("threadId").asText());
      case "agentWebhooks.create":
        {
          CreateAgentWebhookRequest.Builder b = CreateAgentWebhookRequest.builder();
          text(in, "url", b::url);
          list(in, "events", b::events);
          text(in, "description", b::description);
          return client.agentWebhooks().create(b.build());
        }
      case "agentWebhooks.list":
        return client.agentWebhooks().list();
      case "agentWebhooks.get":
        return client.agentWebhooks().get(in.get("id").asText());
      case "agentWebhooks.delete":
        client.agentWebhooks().delete(in.get("id").asText());
        return null;
      case "agentWebhooks.deliveries":
        {
          ListDeliveriesRequest.Builder b = ListDeliveriesRequest.builder();
          integer(in, "limit", b::limit);
          integer(in, "offset", b::offset);
          return client.agentWebhooks().deliveries(in.get("id").asText(), b.build());
        }
      case "agentWebhooks.test":
        return client.agentWebhooks().test(in.get("id").asText());
      case "agentWebhooks.resend":
        return client.agentWebhooks().resend(in.get("id").asText(), in.get("deliveryId").asText());
      default:
        if (GenericOperations.TABLE.containsKey(operation)) {
          return callGeneric(client, GenericOperations.TABLE.get(operation), in);
        }
        throw new IllegalArgumentException("No mapping for operation " + operation);
    }
  }

  // --- Inputs ---------------------------------------------------------------------------------------------

  private static String address(JsonNode in) {
    return in.get("address").asText();
  }

  private static void text(JsonNode in, String key, Consumer<String> set) {
    if (in.has(key)) {
      set.accept(in.get(key).asText());
    }
  }

  private static void integer(JsonNode in, String key, Consumer<Integer> set) {
    if (in.has(key)) {
      set.accept(in.get(key).asInt());
    }
  }

  private static void bool(JsonNode in, String key, Consumer<Boolean> set) {
    if (in.has(key)) {
      set.accept(in.get(key).asBoolean());
    }
  }

  private static void list(JsonNode in, String key, Consumer<List<String>> set) {
    if (in.has(key)) {
      set.accept(strings(in.get(key)));
    }
  }

  /** A date-time input: a {@code $datetime} object is an {@link Instant}, a plain string is sent unchanged. */
  private static void date(JsonNode in, String key, Consumer<Instant> setInstant, Consumer<String> setText) {
    if (in.has(key)) {
      JsonNode value = in.get(key);
      if (value.isObject()) {
        setInstant.accept(Instant.parse(value.get("$datetime").asText()));
      } else {
        setText.accept(value.asText());
      }
    }
  }

  /** A string or an array of strings, as a list. */
  private static List<String> strings(JsonNode node) {
    List<String> out = new ArrayList<>();
    if (node.isArray()) {
      node.forEach(n -> out.add(n.asText()));
    } else {
      out.add(node.asText());
    }
    return out;
  }

  private static AgentRecipient[] recipients(JsonNode node) {
    List<AgentRecipient> out = new ArrayList<>();
    for (JsonNode item : node.isArray() ? node : List.of(node)) {
      out.add(
          item.isTextual()
              ? AgentRecipient.of(item.asText())
              : AgentRecipient.named(item.has("name") ? item.get("name").asText() : null, item.get("address").asText()));
    }
    return out.toArray(new AgentRecipient[0]);
  }

  private static AgentPageRequest page(JsonNode in) {
    AgentPageRequest.Builder b = AgentPageRequest.builder();
    integer(in, "limit", b::limit);
    text(in, "cursor", b::cursor);
    return b.build();
  }

  private static MailboxKeyRequest mailboxKey(JsonNode in) {
    MailboxKeyRequest.Builder b = MailboxKeyRequest.builder();
    text(in, "access", b::access);
    integer(in, "days", b::days);
    text(in, "name", b::name);
    return b.build();
  }

  private static RuleListUpdate ruleList(JsonNode in) {
    RuleListUpdate.Builder b = RuleListUpdate.builder();
    list(in, "allow", b::allow);
    list(in, "block", b::block);
    return b.build();
  }

  private static Object callGeneric(Prawnwire client, GenericOperations.Op op, JsonNode in) {
    ObjectNode rest = ((ObjectNode) in).deepCopy();
    String[] ids = new String[op.path.length];
    for (int i = 0; i < ids.length; i++) {
      ids[i] = rest.remove(op.path[i]).asText();
    }
    ObjectNode payload = rest.size() == 0 ? null : (ObjectNode) WireNames.toWire(rest, op.style);
    return op.call.run(client, ids, payload);
  }

  private static SendWithTemplateRequest templateMessage(JsonNode in) {
    SendWithTemplateRequest.Builder b = SendWithTemplateRequest.builder();
    text(in, "from", b::from);
    recipients(in, "to", b::to, b::to);
    if (in.has("cc")) {
      b.cc(strings(in.get("cc")));
    }
    if (in.has("bcc")) {
      b.bcc(strings(in.get("bcc")));
    }
    if (in.has("replyTo")) {
      b.replyTo(strings(in.get("replyTo")));
    }
    if (in.has("templateId")) {
      b.templateId(in.get("templateId").asInt());
    }
    text(in, "templateAlias", b::templateAlias);
    Map<String, Object> model = new LinkedHashMap<>();
    in.get("templateModel").fields().forEachRemaining(e -> model.put(e.getKey(), Transport.MAPPER.convertValue(e.getValue(), Object.class)));
    b.templateModel(model);
    text(in, "tag", b::tag);
    text(in, "messageStream", b::messageStream);
    bool(in, "inlineCss", b::inlineCss);
    bool(in, "addToContacts", b::addToContacts);
    if (in.has("metadata")) {
      Map<String, String> metadata = new LinkedHashMap<>();
      in.get("metadata").fields().forEachRemaining(e -> metadata.put(e.getKey(), e.getValue().asText()));
      b.metadata(metadata);
    }
    if (in.has("headers")) {
      in.get("headers").fields().forEachRemaining(e -> b.header(e.getKey(), e.getValue().asText()));
    }
    if (in.has("attachments")) {
      for (JsonNode a : in.get("attachments")) {
        Attachment.Builder attachment = Attachment.builder();
        text(a, "filename", attachment::filename);
        text(a, "contentType", attachment::contentType);
        text(a, "contentId", attachment::contentId);
        attachment.contentBase64(a.get("content").asText());
        b.attachment(attachment.build());
      }
    }
    return b.build();
  }

  private static UpsertContactRequest contact(JsonNode in) {
    UpsertContactRequest.Builder b = UpsertContactRequest.builder();
    text(in, "email", b::email);
    text(in, "userId", b::userId);
    if (in.has("language")) {
      b.language(in.get("language").isNull() ? null : in.get("language").asText());
    }
    bool(in, "subscribed", b::subscribed);
    if (in.has("name")) {
      b.name(in.get("name").isNull() ? null : in.get("name").asText());
    }
    if (in.has("fields")) {
      Map<String, Object> fields = new LinkedHashMap<>();
      in.get("fields").fields().forEachRemaining(e -> fields.put(e.getKey(), scalar(e.getValue())));
      b.fields(fields);
    }
    list(in, "tags", b::tags);
    list(in, "lists", b::lists);
    text(in, "consentStatement", b::consentStatement);
    return b.build();
  }

  private static Object scalar(JsonNode value) {
    if (value.isNull()) {
      return null;
    }
    if (value.isIntegralNumber()) {
      return value.longValue();
    }
    return value.isNumber() ? (Object) value.doubleValue() : value.asText();
  }

  private static SendEmailRequest message(JsonNode in) {
    SendEmailRequest.Builder b = SendEmailRequest.builder();
    text(in, "from", b::from);
    recipients(in, "to", b::to, b::to);
    recipients(in, "cc", b::cc, b::cc);
    recipients(in, "bcc", b::bcc, b::bcc);
    recipients(in, "replyTo", b::replyTo, b::replyTo);
    text(in, "subject", b::subject);
    text(in, "html", b::html);
    text(in, "text", b::text);
    text(in, "tag", b::tag);
    bool(in, "trackOpens", b::trackOpens);
    text(in, "messageStream", b::messageStream);
    if (in.has("metadata")) {
      Map<String, String> metadata = new LinkedHashMap<>();
      in.get("metadata").fields().forEachRemaining(e -> metadata.put(e.getKey(), e.getValue().asText()));
      b.metadata(metadata);
    }
    if (in.has("headers")) {
      JsonNode headers = in.get("headers");
      if (headers.isArray()) {
        headers.forEach(h -> b.header(h.get("name").asText(), h.get("value").asText()));
      } else {
        Map<String, String> map = new LinkedHashMap<>();
        headers.fields().forEachRemaining(e -> map.put(e.getKey(), e.getValue().asText()));
        b.headers(map);
      }
    }
    if (in.has("attachments")) {
      for (JsonNode a : in.get("attachments")) {
        Attachment.Builder attachment = Attachment.builder();
        text(a, "filename", attachment::filename);
        text(a, "contentType", attachment::contentType);
        text(a, "contentId", attachment::contentId);
        JsonNode content = a.get("content");
        if (content.isObject()) {
          attachment.content(Base64.getDecoder().decode(content.get("$bytesBase64").asText()));
        } else {
          attachment.contentBase64(content.asText());
        }
        b.attachment(attachment.build());
      }
    }
    return b.build();
  }

  /** A recipient input is one string, or a list of strings. */
  private static void recipients(JsonNode in, String key, Consumer<String> one, Consumer<List<String>> many) {
    if (in.has(key)) {
      if (in.get(key).isArray()) {
        many.accept(strings(in.get(key)));
      } else {
        one.accept(in.get(key).asText());
      }
    }
  }
}
