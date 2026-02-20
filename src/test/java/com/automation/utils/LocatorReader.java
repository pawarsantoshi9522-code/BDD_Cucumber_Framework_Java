package com.automation.utils;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class LocatorReader {

    private static final Map<String, JsonNode> pageLocators = new HashMap<>();
    private static final String[] PAGE_FILES = {
            "HomePage.json",
            "ProductDetailsPage.json",
            "CartPage.json",
            "ContactPage.json"
    };

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            
            for (String pageFile : PAGE_FILES) {
                try (InputStream is = LocatorReader.class
                        .getClassLoader()
                        .getResourceAsStream("locators/" + pageFile)) {

                    if (is != null) {
                        String pageName = pageFile.replace(".json", "");
                        JsonNode locators = mapper.readTree(is);
                        pageLocators.put(pageName, locators);
                    }
                }
            }

            if (pageLocators.isEmpty()) {
                throw new RuntimeException("No locator files found in testdata/locators/");
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to load locator files", e);
        }
    }

    private LocatorReader() {
        // utility class
    }

    // Access locator by page.key format (e.g., "HomePage.home")
    public static String get(String path) {
        String[] parts = path.split("\\.");
        
        if (parts.length < 2) {
            throw new RuntimeException("Invalid locator path format: " + path + ". Use PageName.locatorKey");
        }

        String pageName = parts[0];
        String locatorKey = parts[1];

        JsonNode pageNode = pageLocators.get(pageName);
        if (pageNode == null) {
            throw new RuntimeException("Page locators not found: " + pageName);
        }

        if (!pageNode.has(locatorKey)) {
            throw new RuntimeException("Locator not found: " + locatorKey + " in page: " + pageName);
        }

        return pageNode.get(locatorKey).asText();
    }
}
