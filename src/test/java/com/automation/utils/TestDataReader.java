package com.automation.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class TestDataReader {

    private static JsonNode testData;

    static {
        try (InputStream is = TestDataReader.class
                .getClassLoader()
                .getResourceAsStream("testdata/testdata.json")) {

            if (is == null) {
                throw new RuntimeException("testdata.json not found in resources");
            }

            ObjectMapper mapper = new ObjectMapper();
            testData = mapper.readTree(is);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load testdata.json", e);
        }
    }

    private TestDataReader() {
        // prevent object creation
    }

    // Generic access using dot path
    public static JsonNode get(String path) {
        String[] keys = path.split("\\.");
        JsonNode current = testData;

        for (String key : keys) {
            if (current == null || !current.has(key)) {
                throw new RuntimeException("Invalid test data path: " + path);
            }
            current = current.get(key);
        }
        return current;
    }

    // Convenience methods (optional)
    public static String getString(String path) {
        return get(path).asText();
    }

    public static int getInt(String path) {
        return get(path).asInt();
    }

    public static boolean getBoolean(String path) {
        return get(path).asBoolean();
    }

    public static double getDouble(String path) {
        return get(path).asDouble();
    }
}
