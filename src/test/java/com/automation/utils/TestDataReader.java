package com.automation.utils;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class TestDataReader {

    private static final ObjectMapper mapper = new ObjectMapper();
    private static final Map<String, JsonNode> cache = new HashMap<>();

    private TestDataReader() {
        // utility class
    }

    // Load a feature-specific testdata file (e.g. "add_to_cart" loads testdata/add_to_cart.json)
    private static JsonNode loadFeatureData(String featureFile) {
        return cache.computeIfAbsent(featureFile, key -> {
            String resourcePath = "testdata/" + key + ".json";
            try (InputStream is = TestDataReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
                if (is == null) {
                    throw new RuntimeException("Test data file not found: " + resourcePath);
                }
                return mapper.readTree(is);
            } catch (Exception e) {
                throw new RuntimeException("Failed to load test data file: " + resourcePath, e);
            }
        });
    }

    // Access by: featureFile, "Scenario Name.key"
    // e.g. getString("add_to_cart", "Add a single product to the cart and verify cart entry.productName")
    public static JsonNode get(String featureFile, String path) {
        String[] keys = path.split("\\.");
        JsonNode current = loadFeatureData(featureFile);

        for (String key : keys) {
            if (current == null || !current.has(key)) {
                throw new RuntimeException("Invalid test data path '" + path + "' in feature file '" + featureFile + "'");
            }
            current = current.get(key);
        }
        return current;
    }

    public static String getString(String featureFile, String path) {
        return get(featureFile, path).asText();
    }

    // Resolve key using ScenarioContext - feature file and scenario name derived automatically
    // e.g. TestDataReader.getString(scenarioContext, "productName")
    public static String getString(ScenarioContext context, String key) {
        return get(context.getFeatureFileName(), context.getScenarioName() + "." + key).asText();
    }

    public static int getInt(String featureFile, String path) {
        return get(featureFile, path).asInt();
    }

    public static boolean getBoolean(String featureFile, String path) {
        return get(featureFile, path).asBoolean();
    }

    public static double getDouble(String featureFile, String path) {
        return get(featureFile, path).asDouble();
    }
}
