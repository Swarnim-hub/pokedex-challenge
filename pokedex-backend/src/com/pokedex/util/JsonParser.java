package com.pokedex.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JsonParser {

    public static String extractString(String json, String key) {
        Pattern pattern = Pattern.compile("\"" + key + "\":\\s*\"([^\"]+)\"");
        Matcher matcher = pattern.matcher(json);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public static int extractInt(String json, String key) {
        // "key": 123
        // Allow for spaces
        // Look for digit sequence
        Pattern pattern = Pattern.compile("\"" + key + "\":\\s*(\\d+)");
        Matcher matcher = pattern.matcher(json);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return 0;
    }

    public static Map<String, Integer> extractStats(String json) {
        Map<String, Integer> stats = new HashMap<>();
        // "base_stat":45,
        String[] parts = json.split("\"base_stat\":");
        for (int i = 1; i < parts.length; i++) {
            String part = parts[i];
            try {
                // extract number up to comma or end of brace
                String numStr = part.split("[,}]")[0].trim();
                int value = Integer.parseInt(numStr);

                // extract name
                Pattern namePattern = Pattern.compile("\"name\":\"([a-z\\-]+)\"");
                Matcher nameMatcher = namePattern.matcher(part);
                if (nameMatcher.find()) {
                    String name = nameMatcher.group(1);
                    stats.put(name, value);
                }
            } catch (Exception e) {
                // ignore parse error in loop
            }
        }
        return stats;
    }

    public static List<String> extractTypes(String json) {
        List<String> types = new ArrayList<>();
        int typesIndex = json.indexOf("\"types\"");
        if (typesIndex == -1)
            return types;

        String typesSection = json.substring(typesIndex);
        int arrayEnd = typesSection.indexOf("]");
        if (arrayEnd != -1) {
            typesSection = typesSection.substring(0, arrayEnd);
            Pattern p = Pattern.compile("\"name\":\"([a-z]+)\"");
            Matcher m = p.matcher(typesSection);
            while (m.find()) {
                types.add(m.group(1));
            }
        }
        return types;
    }

    public static String extractSprite(String json) {
        Pattern p = Pattern.compile("\"front_default\":\"([^\"]+)\"");
        Matcher m = p.matcher(json);
        if (m.find()) {
            return m.group(1);
        }
        return null;
    }

    public static String toJson(Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        int i = 0;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            sb.append("\"").append(entry.getKey()).append("\":");
            Object val = entry.getValue();
            if (val instanceof String) {
                sb.append("\"").append(val).append("\"");
            } else if (val instanceof Integer) {
                sb.append(val);
            } else if (val instanceof List) {
                sb.append("[");
                List<?> list = (List<?>) val;
                for (int j = 0; j < list.size(); j++) {
                    sb.append("\"").append(list.get(j)).append("\"");
                    if (j < list.size() - 1)
                        sb.append(",");
                }
                sb.append("]");
            } else if (val instanceof Map) {
                sb.append("{");
                Map<?, ?> subMap = (Map<?, ?>) val;
                int k = 0;
                for (Map.Entry<?, ?> subEntry : subMap.entrySet()) {
                    sb.append("\"").append(subEntry.getKey()).append("\":").append(subEntry.getValue());
                    if (k < subMap.size() - 1)
                        sb.append(",");
                    k++;
                }
                sb.append("}");
            }
            if (i < map.size() - 1)
                sb.append(",");
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    public static List<String> extractNamesList(String json) {
        List<String> names = new ArrayList<>();
        // "results": [ { "name": "bulbasaur", ... }, ... ]
        int resultsIndex = json.indexOf("\"results\"");
        if (resultsIndex == -1)
            return names;

        String section = json.substring(resultsIndex);
        Pattern p = Pattern.compile("\"name\":\"([a-z0-9\\-]+)\"");
        Matcher m = p.matcher(section);
        while (m.find()) {
            names.add(m.group(1));
        }
        return names;
    }
}
