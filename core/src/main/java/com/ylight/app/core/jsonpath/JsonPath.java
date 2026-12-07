/* Vendored semantics from MediaServiceCore (MIT): a field carries one or more
 * JSON paths; the first path that resolves supplies the value. */
package com.ylight.app.core.jsonpath;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
@Repeatable(JsonPaths.class)
public @interface JsonPath {
    /** Paths for the desired json element, tried in order. */
    String[] value();
}
