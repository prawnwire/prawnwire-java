package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/** The naming rules of the Templates and Newsletters operations (conformance README, 2.1), for the harness. */
final class WireNames {
  private static final JsonNodeFactory F = JsonNodeFactory.instance;

  /** Values under these keys keep their own names, nested keys included. */
  private static final Set<String> VERBATIM =
      Arrays.stream(
              ("fields metadata properties templateModel testRenderModel suggestedTemplateModel blocks trigger config scope criteria rule"
                      + " style listBlocks allBlocks goal lanes steps lists event email")
                  .split(" "))
          .collect(Collectors.toSet());

  private WireNames() {}

  private static String wire(String key, String style) {
    if (style.equals("email")) {
      String pascal = Character.toUpperCase(key.charAt(0)) + key.substring(1);
      boolean keep = pascal.equals("TemplateId") || pascal.equals("AssociatedServerId");
      return pascal.endsWith("Id") && !keep ? pascal.substring(0, pascal.length() - 2) + "ID" : pascal;
    }
    StringBuilder out = new StringBuilder();
    for (char c : key.toCharArray()) {
      if (Character.isUpperCase(c)) {
        out.append('_').append(Character.toLowerCase(c));
      } else {
        out.append(c);
      }
    }
    return out.toString();
  }

  private static String camel(String key) {
    if (Character.isUpperCase(key.charAt(0))) {
      String lower = Character.toLowerCase(key.charAt(0)) + key.substring(1);
      return lower.endsWith("ID") ? lower.substring(0, lower.length() - 2) + "Id" : lower;
    }
    String[] parts = key.split("_");
    StringBuilder out = new StringBuilder(parts[0]);
    for (int i = 1; i < parts.length; i++) {
      if (!parts[i].isEmpty()) {
        out.append(Character.toUpperCase(parts[i].charAt(0))).append(parts[i].substring(1));
      }
    }
    return out.toString();
  }

  private static JsonNode rename(JsonNode node, Function<String, String> name, boolean wireSide) {
    if (node.isObject()) {
      ObjectNode out = F.objectNode();
      for (Iterator<Map.Entry<String, JsonNode>> it = node.fields(); it.hasNext(); ) {
        Map.Entry<String, JsonNode> e = it.next();
        String camel = wireSide ? camel(e.getKey()) : e.getKey();
        out.set(name.apply(e.getKey()), VERBATIM.contains(camel) ? e.getValue().deepCopy() : rename(e.getValue(), name, wireSide));
      }
      return out;
    }
    if (node.isArray()) {
      ArrayNode out = F.arrayNode();
      node.forEach(item -> out.add(rename(item, name, wireSide)));
      return out;
    }
    return node.deepCopy();
  }

  /** A neutral camelCase input as the route writes it. */
  static JsonNode toWire(JsonNode node, String style) {
    return rename(node, key -> wire(key, style), false);
  }

  /** A wire answer in the neutral camelCase form. */
  static JsonNode toNeutral(JsonNode node) {
    return rename(node, WireNames::camel, true);
  }
}
