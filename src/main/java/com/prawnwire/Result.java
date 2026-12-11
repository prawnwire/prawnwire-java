package com.prawnwire;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** The base of every result type. It only supplies a {@code toString} that hides secrets. */
abstract class Result {
  /** Prints the type and its fields. Fields holding a secret (a key, a webhook secret) print as {@code ***}. */
  @Override
  public String toString() {
    List<Class<?>> chain = new ArrayList<>();
    for (Class<?> c = getClass(); c != Result.class; c = c.getSuperclass()) {
      chain.add(c);
    }
    Collections.reverse(chain);
    StringBuilder out = new StringBuilder(getClass().getSimpleName()).append('{');
    boolean first = true;
    for (Class<?> c : chain) {
      for (Field f : c.getDeclaredFields()) {
        if (Modifier.isStatic(f.getModifiers()) || Modifier.isTransient(f.getModifiers())) {
          continue;
        }
        try {
          f.setAccessible(true);
          out.append(first ? "" : ", ")
              .append(f.getName())
              .append('=')
              .append(f.isAnnotationPresent(Redacted.class) ? "***" : f.get(this));
          first = false;
        } catch (IllegalAccessException e) {
          throw new IllegalStateException(e);
        }
      }
    }
    return out.append('}').toString();
  }
}
