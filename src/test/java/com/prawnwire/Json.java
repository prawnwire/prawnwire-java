package com.prawnwire;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/** Comparing JSON the way the conformance suite does, and turning SDK results into neutral JSON. */
final class Json {
  private static final JsonNodeFactory F = JsonNodeFactory.instance;

  private Json() {}

  /** Deep equality where {@code true} is not {@code 1} and a string is not a number. Key order is ignored. */
  static boolean same(JsonNode actual, JsonNode expected) {
    if (actual.isBoolean() || expected.isBoolean()) {
      return actual.isBoolean() && expected.isBoolean() && actual.booleanValue() == expected.booleanValue();
    }
    if (actual.isNumber() && expected.isNumber()) {
      return actual.decimalValue().compareTo(expected.decimalValue()) == 0;
    }
    if (actual.isObject() && expected.isObject()) {
      if (actual.size() != expected.size()) {
        return false;
      }
      for (Iterator<Map.Entry<String, JsonNode>> it = expected.fields(); it.hasNext(); ) {
        Map.Entry<String, JsonNode> e = it.next();
        JsonNode other = actual.get(e.getKey());
        if (other == null || !same(other, e.getValue())) {
          return false;
        }
      }
      return true;
    }
    if (actual.isArray() && expected.isArray()) {
      if (actual.size() != expected.size()) {
        return false;
      }
      for (int i = 0; i < actual.size(); i++) {
        if (!same(actual.get(i), expected.get(i))) {
          return false;
        }
      }
      return true;
    }
    return actual.getNodeType() == expected.getNodeType() && actual.equals(expected);
  }

  /**
   * The expected result against what the SDK returned, as neutral JSON. Every expected key must be in the
   * actual value. A key of the actual value that is not expected must be {@code null}: a Java getter cannot tell a
   * field the API left out from one it sent as null.
   */
  static boolean matches(JsonNode actual, JsonNode expected) {
    if (actual.isObject() && expected.isObject()) {
      for (Iterator<Map.Entry<String, JsonNode>> it = expected.fields(); it.hasNext(); ) {
        Map.Entry<String, JsonNode> e = it.next();
        JsonNode other = actual.get(e.getKey());
        if (other == null || !matches(other, e.getValue())) {
          return false;
        }
      }
      for (Iterator<Map.Entry<String, JsonNode>> it = actual.fields(); it.hasNext(); ) {
        Map.Entry<String, JsonNode> e = it.next();
        if (!expected.has(e.getKey()) && !e.getValue().isNull()) {
          return false;
        }
      }
      return true;
    }
    if (actual.isArray() && expected.isArray()) {
      if (actual.size() != expected.size()) {
        return false;
      }
      for (int i = 0; i < actual.size(); i++) {
        if (!matches(actual.get(i), expected.get(i))) {
          return false;
        }
      }
      return true;
    }
    return same(actual, expected);
  }

  /** An SDK result as neutral JSON: the names of its getters, {@code metadata} and contact fields untouched. */
  static JsonNode neutral(Object value) {
    if (value == null) {
      return F.nullNode();
    }
    if (value instanceof JsonNode) {
      return WireNames.toNeutral((JsonNode) value);
    }
    if (value instanceof String) {
      return F.textNode((String) value);
    }
    if (value instanceof Boolean) {
      return F.booleanNode((Boolean) value);
    }
    if (value instanceof Number) {
      return Transport.MAPPER.valueToTree(value);
    }
    if (value instanceof Map) {
      ObjectNode out = F.objectNode();
      ((Map<?, ?>) value).forEach((k, v) -> out.set(String.valueOf(k), neutral(v)));
      return out;
    }
    if (value instanceof Collection) {
      ArrayNode out = F.arrayNode();
      ((Collection<?>) value).forEach(v -> out.add(neutral(v)));
      return out;
    }
    if (value instanceof AttachmentDownload) {
      AttachmentDownload download = (AttachmentDownload) value;
      ObjectNode out = F.objectNode();
      out.put("contentBase64", Base64.getEncoder().encodeToString(download.getContent()));
      out.put("contentType", download.getContentType());
      out.put("filename", download.getFilename());
      return out;
    }
    return bean(value);
  }

  /** A result object as JSON, from its public getters. A getter {@code hasX()} says whether {@code x} is present. */
  private static JsonNode bean(Object value) {
    ObjectNode out = F.objectNode();
    Class<?> type = value.getClass();
    try {
      for (Method method : type.getMethods()) {
        String name = method.getName();
        if (method.getParameterCount() != 0
            || Modifier.isStatic(method.getModifiers())
            || method.getDeclaringClass() == Object.class
            || method.getReturnType() == void.class) {
          continue;
        }
        String key;
        if (name.startsWith("get") && name.length() > 3) {
          key = lower(name.substring(3));
        } else if (name.startsWith("is") && name.length() > 2) {
          key = lower(name.substring(2));
        } else if (name.equals("canSend")) {
          key = name;
        } else {
          continue;
        }
        if (key.equals("default")) {
          key = "isDefault";
        }
        if (hasMarkerSaysAbsent(type, value, key)) {
          continue;
        }
        out.set(key, neutral(method.invoke(value)));
      }
    } catch (IllegalAccessException | InvocationTargetException e) {
      throw new IllegalStateException(e);
    }
    return out;
  }

  private static boolean hasMarkerSaysAbsent(Class<?> type, Object value, String key) throws IllegalAccessException, InvocationTargetException {
    try {
      Method has = type.getMethod("has" + Character.toUpperCase(key.charAt(0)) + key.substring(1));
      return !((Boolean) has.invoke(value));
    } catch (NoSuchMethodException e) {
      return false;
    }
  }

  private static String lower(String s) {
    return Character.toLowerCase(s.charAt(0)) + s.substring(1);
  }
}
