package com.automation.utils;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class LocatorReader {

    private static final ObjectMapper mapper = new ObjectMapper();
    private static final Map<String, JsonNode> cache = new HashMap<>();

    private LocatorReader() {
        // utility class - prevent instantiation
    }

    // Load a page-specific locator file (e.g. "HomePage" loads locators/HomePage.json)
    private static JsonNode loadPageLocators(String pageName) {
        return cache.computeIfAbsent(pageName, key -> {
            String resourcePath = "locators/" + key + ".json";
            try (InputStream is = LocatorReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
                if (is == null) {
                    throw new RuntimeException("Locator file not found: " + resourcePath + ". Available pages: " + getAvailablePages());
                }
                return mapper.readTree(is);
            } catch (Exception e) {
                throw new RuntimeException("Failed to load locator file: " + resourcePath, e);
            }
        });
    }

    /**
     * Get locator by page.key format (e.g., "HomePage.home")
     * 
     * @param path The locator path in format "PageName.locatorKey"
     * @return The locator string
     * @throws RuntimeException if page or locator not found
     */
    public static String get(String path) {
        String[] parts = path.split("\\.");
        
        if (parts.length < 2) {
            throw new RuntimeException("Invalid locator path format: '" + path 
                + "'. Use PageName.locatorKey format. Available pages: " + getAvailablePages());
        }

        String pageName = parts[0];
        String locatorKey = parts[1];

        JsonNode pageNode = loadPageLocators(pageName);
        
        if (!pageNode.has(locatorKey)) {
            throw new RuntimeException("Locator not found: '" + locatorKey 
                + "' in page: '" + pageName + "'. Available locators: " + getAvailableLocators(pageName));
        }

        return pageNode.get(locatorKey).asText();
    }

    /**
     * Get JsonNode for advanced locator operations
     */
    public static JsonNode getNode(String pageName, String locatorKey) {
        JsonNode pageNode = loadPageLocators(pageName);
        
        if (!pageNode.has(locatorKey)) {
            throw new RuntimeException("Locator not found: '" + locatorKey 
                + "' in page: '" + pageName + "'. Available locators: " + getAvailableLocators(pageName));
        }

        return pageNode.get(locatorKey);
    }

    /**
     * Get list of all available (loaded) page names for debugging
     */
    public static String getAvailablePages() {
        return cache.isEmpty() ? "None loaded yet (lazy loading)" : String.join(", ", cache.keySet());
    }

    /**
     * Get list of all available locators for a specific page
     */
    public static String getAvailableLocators(String pageName) {
        try {
            JsonNode pageNode = loadPageLocators(pageName);
            StringBuilder locators = new StringBuilder();
            pageNode.fieldNames().forEachRemaining(field -> {
                if (locators.length() > 0) locators.append(", ");
                locators.append(field);
            });
            return locators.toString();
        } catch (Exception e) {
            return "Page not found or failed to load";
        }
    }

    /**
     * Check if a page has been loaded
     */
    public static boolean hasPage(String pageName) {
        return cache.containsKey(pageName);
    }

    /**
     * Preload a page's locators (optional optimization)
     */
    public static void preloadPage(String pageName) {
        loadPageLocators(pageName);
    }

    /**
     * Get total number of loaded pages (for diagnostics)
     */
    public static int getLoadedPagesCount() {
        return cache.size();
    }

    /**
     * Clear cache (useful for testing)
     */
    public static void clearCache() {
        cache.clear();
    }
}
