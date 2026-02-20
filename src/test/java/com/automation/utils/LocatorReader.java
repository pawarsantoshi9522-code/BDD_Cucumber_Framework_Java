package com.automation.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class LocatorReader {

    private static JsonNode locators;

    static {
        try (InputStream is = LocatorReader.class
                .getClassLoader()
                .getResourceAsStream("testdata/locators.json")) {

            if (is == null) {
                throw new RuntimeException("locators.json not found in resources");
            }

            ObjectMapper mapper = new ObjectMapper();
            locators = mapper.readTree(is);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load locators.json", e);
        }
    }

    private LocatorReader() {
        // utility class
    }

    // Generic dot-path access
    public static String get(String path) {
        String[] keys = path.split("\\.");
        JsonNode current = locators;

        for (String key : keys) {
            if (current == null || !current.has(key)) {
                throw new RuntimeException("Invalid locator path: " + path);
            }
            current = current.get(key);
        }

        return current.asText();
    }
}
