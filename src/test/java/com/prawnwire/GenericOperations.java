package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The Templates and Newsletters operations of the suite: the style of their names, their path parameters in order, and the
 * call. They take and return JSON objects under the API's own names.
 */
final class GenericOperations {
  private GenericOperations() {}

  /** One call: the client, the path parameter values, and the payload (null when the case has none). */
  interface Call {
    JsonNode run(Prawnwire client, String[] ids, ObjectNode payload);
  }

  /** One operation of the table. */
  static final class Op {
    final String style;
    final String[] path;
    final Call call;

    Op(String style, String[] path, Call call) {
      this.style = style;
      this.path = path;
      this.call = call;
    }
  }

  static final Map<String, Op> TABLE = new LinkedHashMap<>();

  private static void put(String id, String style, String[] path, Call call) {
    TABLE.put(id, new Op(style, path, call));
  }

  private static ObjectNode orEmpty(ObjectNode payload) {
    return payload == null ? Body.object() : payload;
  }

  private static Map<String, Object> query(ObjectNode payload) {
    Map<String, Object> query = new LinkedHashMap<>();
    payload.fields().forEachRemaining(e -> query.put(e.getKey(), e.getValue().isNull() ? null : e.getValue().asText()));
    return query;
  }

  private static List<ObjectNode> items(ObjectNode payload, String key) {
    List<ObjectNode> items = new ArrayList<>();
    payload.get(key).forEach(item -> items.add((ObjectNode) item));
    return items;
  }

  static {
    put("templates.list", "email", new String[] {}, (c, ids, p) -> p == null ? c.templates().list() : c.templates().list(query(p)));
    put("templates.create", "email", new String[] {}, (c, ids, p) -> c.templates().create(orEmpty(p)));
    put("templates.validate", "email", new String[] {}, (c, ids, p) -> c.templates().validate(orEmpty(p)));
    put("templates.stats", "email", new String[] {"templateIdOrAlias"}, (c, ids, p) -> c.templates().stats(ids[0]));
    put("templates.get", "email", new String[] {"templateIdOrAlias"}, (c, ids, p) -> c.templates().get(ids[0]));
    put("templates.edit", "email", new String[] {"templateIdOrAlias"}, (c, ids, p) -> c.templates().edit(ids[0], orEmpty(p)));
    put("templates.delete", "email", new String[] {"templateIdOrAlias"}, (c, ids, p) -> c.templates().delete(ids[0]));
    put("suppressions.settings", "email", new String[] {"stream"}, (c, ids, p) -> c.suppressions().settings(ids[0]));
    put("suppressions.updateSettings", "email", new String[] {"stream"}, (c, ids, p) -> c.suppressions().updateSettings(ids[0], orEmpty(p)));
    put("contacts.batch", "snake", new String[] {}, (c, ids, p) -> c.contacts().batch(items(p, "contacts")));
    put("contacts.delete", "snake", new String[] {}, (c, ids, p) -> c.contacts().delete(orEmpty(p)));
    put("contacts.suppression", "snake", new String[] {}, (c, ids, p) -> p == null ? c.contacts().suppression() : c.contacts().suppression(query(p)));
    put("contacts.suppressionRemove", "snake", new String[] {}, (c, ids, p) -> c.contacts().suppressionRemove(orEmpty(p)));
    put("events.send", "snake", new String[] {}, (c, ids, p) -> c.events().send(orEmpty(p)));
    put("events.batch", "snake", new String[] {}, (c, ids, p) -> c.events().batch(items(p, "events")));
    put("events.names", "snake", new String[] {}, (c, ids, p) -> c.events().names());
    put("events.declare", "snake", new String[] {}, (c, ids, p) -> c.events().declare(orEmpty(p)));
    put("lists.create", "snake", new String[] {}, (c, ids, p) -> c.lists().create(orEmpty(p)));
    put("fields.create", "snake", new String[] {}, (c, ids, p) -> c.fields().create(orEmpty(p)));
    put("fields.delete", "snake", new String[] {"key"}, (c, ids, p) -> c.fields().delete(ids[0]));
    put("sendingAddresses.list", "snake", new String[] {}, (c, ids, p) -> c.sendingAddresses().list());
    put("campaigns.list", "snake", new String[] {}, (c, ids, p) -> p == null ? c.campaigns().list() : c.campaigns().list(query(p)));
    put("campaigns.create", "snake", new String[] {}, (c, ids, p) -> c.campaigns().create(orEmpty(p)));
    put("campaigns.get", "snake", new String[] {"campaignId"}, (c, ids, p) -> c.campaigns().get(ids[0]));
    put("campaigns.update", "snake", new String[] {"campaignId"}, (c, ids, p) -> c.campaigns().update(ids[0], orEmpty(p)));
    put("campaigns.duplicate", "snake", new String[] {"campaignId"}, (c, ids, p) -> c.campaigns().duplicate(ids[0]));
    put("campaigns.submit", "snake", new String[] {"campaignId"}, (c, ids, p) -> p == null ? c.campaigns().submit(ids[0]) : c.campaigns().submit(ids[0], p));
    put("campaigns.schedule", "snake", new String[] {"campaignId"}, (c, ids, p) -> c.campaigns().schedule(ids[0], orEmpty(p)));
    put("campaigns.pause", "snake", new String[] {"campaignId"}, (c, ids, p) -> c.campaigns().pause(ids[0]));
    put("campaigns.resume", "snake", new String[] {"campaignId"}, (c, ids, p) -> c.campaigns().resume(ids[0]));
    put("campaigns.cancel", "snake", new String[] {"campaignId"}, (c, ids, p) -> c.campaigns().cancel(ids[0]));
    put("campaigns.report", "snake", new String[] {"campaignId"}, (c, ids, p) -> c.campaigns().report(ids[0]));
    put("flows.list", "snake", new String[] {}, (c, ids, p) -> p == null ? c.flows().list() : c.flows().list(query(p)));
    put("flows.create", "snake", new String[] {}, (c, ids, p) -> c.flows().create(orEmpty(p)));
    put("flows.get", "snake", new String[] {"flowId"}, (c, ids, p) -> c.flows().get(ids[0]));
    put("flows.update", "snake", new String[] {"flowId"}, (c, ids, p) -> c.flows().update(ids[0], orEmpty(p)));
    put("flows.duplicate", "snake", new String[] {"flowId"}, (c, ids, p) -> c.flows().duplicate(ids[0]));
    put("flows.turnOn", "snake", new String[] {"flowId"}, (c, ids, p) -> c.flows().turnOn(ids[0]));
    put("flows.turnOff", "snake", new String[] {"flowId"}, (c, ids, p) -> c.flows().turnOff(ids[0]));
    put("flows.pause", "snake", new String[] {"flowId"}, (c, ids, p) -> c.flows().pause(ids[0]));
    put("flows.resume", "snake", new String[] {"flowId"}, (c, ids, p) -> c.flows().resume(ids[0]));
    put("flows.stop", "snake", new String[] {"flowId"}, (c, ids, p) -> c.flows().stop(ids[0]));
    put("flows.backfill", "snake", new String[] {"flowId"}, (c, ids, p) -> c.flows().backfill(ids[0], orEmpty(p)));
    put("flows.report", "snake", new String[] {"flowId"}, (c, ids, p) -> c.flows().report(ids[0]));
    put("lists.get", "snake", new String[] {"listId"}, (c, ids, p) -> c.lists().get(ids[0]));
    put("lists.update", "snake", new String[] {"listId"}, (c, ids, p) -> c.lists().update(ids[0], orEmpty(p)));
    put("lists.delete", "snake", new String[] {"listId"}, (c, ids, p) -> c.lists().delete(ids[0]));
    put("segments.list", "snake", new String[] {}, (c, ids, p) -> p == null ? c.segments().list() : c.segments().list(query(p)));
    put("segments.create", "snake", new String[] {}, (c, ids, p) -> c.segments().create(orEmpty(p)));
    put("segments.count", "snake", new String[] {}, (c, ids, p) -> c.segments().count(orEmpty(p)));
    put("segments.update", "snake", new String[] {"segmentId"}, (c, ids, p) -> c.segments().update(ids[0], orEmpty(p)));
    put("segments.delete", "snake", new String[] {"segmentId"}, (c, ids, p) -> c.segments().delete(ids[0]));
    put("forms.list", "snake", new String[] {}, (c, ids, p) -> c.forms().list());
    put("forms.create", "snake", new String[] {}, (c, ids, p) -> c.forms().create(orEmpty(p)));
    put("forms.update", "snake", new String[] {"formId"}, (c, ids, p) -> c.forms().update(ids[0], orEmpty(p)));
    put("forms.delete", "snake", new String[] {"formId"}, (c, ids, p) -> c.forms().delete(ids[0]));
    put("goals.list", "snake", new String[] {}, (c, ids, p) -> c.goals().list());
    put("goals.create", "snake", new String[] {}, (c, ids, p) -> c.goals().create(orEmpty(p)));
    put("goals.update", "snake", new String[] {"goalId"}, (c, ids, p) -> c.goals().update(ids[0], orEmpty(p)));
    put("goals.delete", "snake", new String[] {"goalId"}, (c, ids, p) -> c.goals().delete(ids[0]));
    put("folders.list", "snake", new String[] {}, (c, ids, p) -> p == null ? c.folders().list() : c.folders().list(query(p)));
    put("folders.create", "snake", new String[] {}, (c, ids, p) -> c.folders().create(orEmpty(p)));
    put("folders.rename", "snake", new String[] {"folderId"}, (c, ids, p) -> c.folders().rename(ids[0], orEmpty(p)));
    put("folders.delete", "snake", new String[] {"folderId"}, (c, ids, p) -> c.folders().delete(ids[0]));
    put("folders.move", "snake", new String[] {}, (c, ids, p) -> c.folders().move(orEmpty(p)));
    put("campaigns.attachGoal", "snake", new String[] {"campaignId"}, (c, ids, p) -> c.campaigns().attachGoal(ids[0], orEmpty(p)));
    put("newsletters.render", "snake", new String[] {}, (c, ids, p) -> c.newsletters().render(orEmpty(p)));
    put("newsletters.check", "snake", new String[] {}, (c, ids, p) -> c.newsletters().check(orEmpty(p)));
    put("newsletters.test", "snake", new String[] {}, (c, ids, p) -> c.newsletters().test(orEmpty(p)));
    put("themes.list", "snake", new String[] {}, (c, ids, p) -> c.themes().list());
    put("themes.create", "snake", new String[] {}, (c, ids, p) -> c.themes().create(orEmpty(p)));
    put("themes.update", "snake", new String[] {"themeId"}, (c, ids, p) -> c.themes().update(ids[0], orEmpty(p)));
    put("themes.delete", "snake", new String[] {"themeId"}, (c, ids, p) -> c.themes().delete(ids[0]));
    put("themes.setDefault", "snake", new String[] {"themeId"}, (c, ids, p) -> c.themes().setDefault(ids[0]));
    put("components.list", "snake", new String[] {}, (c, ids, p) -> p == null ? c.components().list() : c.components().list(query(p)));
    put("components.create", "snake", new String[] {}, (c, ids, p) -> c.components().create(orEmpty(p)));
    put("components.get", "snake", new String[] {"componentId"}, (c, ids, p) -> c.components().get(ids[0]));
    put("components.update", "snake", new String[] {"componentId"}, (c, ids, p) -> c.components().update(ids[0], orEmpty(p)));
    put("components.delete", "snake", new String[] {"componentId"}, (c, ids, p) -> c.components().delete(ids[0]));
    put("footers.list", "snake", new String[] {}, (c, ids, p) -> c.footers().list());
    put("footers.create", "snake", new String[] {}, (c, ids, p) -> c.footers().create(orEmpty(p)));
    put("footers.update", "snake", new String[] {"footerId"}, (c, ids, p) -> c.footers().update(ids[0], orEmpty(p)));
    put("footers.delete", "snake", new String[] {"footerId"}, (c, ids, p) -> c.footers().delete(ids[0]));
    put("footers.setDefault", "snake", new String[] {"footerId"}, (c, ids, p) -> c.footers().setDefault(ids[0]));
    put("lists.setFooter", "snake", new String[] {"listId"}, (c, ids, p) -> c.lists().setFooter(ids[0], orEmpty(p)));
    put("assets.list", "snake", new String[] {}, (c, ids, p) -> p == null ? c.assets().list() : c.assets().list(query(p)));
    put("assets.upload", "snake", new String[] {}, (c, ids, p) -> c.assets().upload(orEmpty(p)));
    put("assets.update", "snake", new String[] {"assetId"}, (c, ids, p) -> c.assets().update(ids[0], orEmpty(p)));
    put("assets.delete", "snake", new String[] {"assetId"}, (c, ids, p) -> c.assets().delete(ids[0]));
  }
}
