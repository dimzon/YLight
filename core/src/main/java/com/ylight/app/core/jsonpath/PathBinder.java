package com.ylight.app.core.jsonpath;

import org.json.JSONArray;
import org.json.JSONObject;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * Minimal binder honoring MediaServiceCore's @JsonPath semantics:
 * each annotated field lists fallback paths, the first one that resolves wins.
 *
 * Supported path grammar (the subset the vendored DTOs use):
 *   $.name.name2
 *   $.name[0].name2
 *   $.name[*].name2
 *   $.name[*].sub[*].value
 */
public final class PathBinder {

    private PathBinder() {
    }

    public static <T> T bind(JSONObject json, Class<T> type) {
        if (json == null) {
            return null;
        }
        T instance;
        try {
            instance = type.newInstance();
        } catch (Exception e) {
            throw new IllegalArgumentException("Cannot instantiate " + type, e);
        }
        for (Field field : type.getDeclaredFields()) {
            JsonPath[] annotations = field.getAnnotationsByType(JsonPath.class);
            if (annotations == null || annotations.length == 0) {
                continue;
            }
            List<Object> values = null;
            for (int a = 0; a < annotations.length && (values == null || values.isEmpty()); a++) {
                for (String path : annotations[a].value()) {
                    values = select(json, path);
                    if (!values.isEmpty()) {
                        break;
                    }
                }
            }
            if (values == null || values.isEmpty()) {
                continue;
            }
            Object converted = convert(values, field.getType(), field.getGenericType());
            if (converted == null) {
                continue;
            }
            try {
                field.setAccessible(true);
                field.set(instance, converted);
            } catch (Exception ignored) {
                // A mismatched optional field is skipped, like the original binder.
            }
        }
        return instance;
    }

    // -------------------------------------------------------------- selection

    private static final int TOKEN_NAME = 0;
    private static final int TOKEN_INDEX = 1;
    private static final int TOKEN_STAR = 2;

    private static final class Token {
        final int kind;
        final String name;
        final int index;

        Token(int kind, String name, int index) {
            this.kind = kind;
            this.name = name;
            this.index = index;
        }
    }

    private static List<Token> parse(String path) {
        List<Token> tokens = new ArrayList<Token>();
        int position = 0;
        int length = path.length();
        while (position < length) {
            char c = path.charAt(position);
            if (c == '$') {
                position++;
            } else if (c == '.') {
                position++;
            } else if (c == '[') {
                int close = path.indexOf(']', position);
                if (close < 0) {
                    break;
                }
                String inside = path.substring(position + 1, close);
                if ("*".equals(inside)) {
                    tokens.add(new Token(TOKEN_STAR, null, 0));
                } else {
                    try {
                        tokens.add(new Token(TOKEN_INDEX, null, Integer.parseInt(inside)));
                    } catch (NumberFormatException ignored) {
                        return new ArrayList<Token>(); // unsupported selector
                    }
                }
                position = close + 1;
            } else {
                int end = position;
                while (end < length && path.charAt(end) != '.' && path.charAt(end) != '[') {
                    end++;
                }
                tokens.add(new Token(TOKEN_NAME, path.substring(position, end), 0));
                position = end;
            }
        }
        return tokens;
    }

    /** Resolves the path and returns the raw values it selects. */
    public static List<Object> select(JSONObject root, String path) {
        List<Token> tokens = parse(path);
        if (tokens.isEmpty()) {
            return new ArrayList<Object>();
        }
        List<Object> current = new ArrayList<Object>();
        current.add(root);
        for (Token token : tokens) {
            List<Object> next = new ArrayList<Object>();
            for (Object node : current) {
                switch (token.kind) {
                    case TOKEN_NAME: {
                        if (node instanceof JSONObject) {
                            Object value = ((JSONObject) node).opt(token.name);
                            if (value != null) {
                                next.add(value);
                            }
                        }
                        break;
                    }
                    case TOKEN_INDEX: {
                        if (node instanceof JSONArray) {
                            JSONArray array = (JSONArray) node;
                            if (token.index >= 0 && token.index < array.length()) {
                                Object value = array.opt(token.index);
                                if (value != null) {
                                    next.add(value);
                                }
                            }
                        }
                        break;
                    }
                    default: {
                        if (node instanceof JSONArray) {
                            JSONArray array = (JSONArray) node;
                            for (int i = 0; i < array.length(); i++) {
                                Object value = array.opt(i);
                                if (value != null) {
                                    next.add(value);
                                }
                            }
                        }
                        break;
                    }
                }
            }
            current = next;
            if (current.isEmpty()) {
                return current;
            }
        }
        // Drop terminal JSON nulls that org.json reports as JSONObject.NULL.
        List<Object> result = new ArrayList<Object>();
        for (Object value : current) {
            if (value instanceof JSONObject
                    && ((JSONObject) value).length() == 0) {
                continue;
            }
            result.add(value);
        }
        return result;
    }

    // ------------------------------------------------------------ conversion

    private static Object convert(List<Object> raw, Class<?> type, Type genericType) {
        if (List.class.isAssignableFrom(type)) {
            Class<?> elementType = String.class;
            if (genericType instanceof ParameterizedType) {
                Type argument = ((ParameterizedType) genericType).getActualTypeArguments()[0];
                if (argument instanceof Class) {
                    elementType = (Class<?>) argument;
                }
            }
            List<Object> list = new ArrayList<Object>();
            for (Object value : raw) {
                Object converted = convertSingle(value, elementType);
                if (converted != null) {
                    list.add(converted);
                }
            }
            return list.isEmpty() ? null : list;
        }
        return convertSingle(raw.get(0), type);
    }

    private static Object convertSingle(Object value, Class<?> type) {
        if (value == null) {
            return null;
        }
        if (type == String.class) {
            if (value instanceof JSONObject) {
                return textOf((JSONObject) value);
            }
            return value.toString();
        }
        if (type == int.class || type == Integer.class) {
            if (value instanceof Number) {
                return ((Number) value).intValue();
            }
            try {
                return Integer.parseInt(value.toString());
            } catch (NumberFormatException e) {
                return null;
            }
        }
        if (type == long.class || type == Long.class) {
            if (value instanceof Number) {
                return ((Number) value).longValue();
            }
            try {
                return Long.parseLong(value.toString());
            } catch (NumberFormatException e) {
                return null;
            }
        }
        if (type == boolean.class || type == Boolean.class) {
            if (value instanceof Boolean) {
                return value;
            }
            return Boolean.parseBoolean(value.toString());
        }
        if (type == CharSequence.class) {
            return value.toString();
        }
        if (value instanceof JSONObject) {
            return bind((JSONObject) value, type);
        }
        return null;
    }

    /** simpleText or concatenated runs of a YTM text object. */
    private static String textOf(JSONObject object) {
        String simple = object.optString("simpleText", null);
        if (simple != null && !simple.isEmpty()) {
            return simple;
        }
        JSONArray runs = object.optJSONArray("runs");
        if (runs == null) {
            return null;
        }
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < runs.length(); i++) {
            builder.append(runs.optJSONObject(i).optString("text", ""));
        }
        return builder.toString();
    }
}
