package com.automation.utils;

import com.microsoft.playwright.*;

public class DriverFactory {

    private static Playwright playwright;
    private static Browser browser;
    private static Page page;

    // Create browser & page
    public static void init() {
        if (playwright == null) {
            // GitHub Actions (and most CI systems) set CI=true automatically
            // Run headless in pipeline, use config.properties value locally
            boolean isCI = "true".equalsIgnoreCase(System.getenv("CI"));
            boolean headless = isCI || Boolean.parseBoolean(ConfigReader.get("headless"));

            playwright = Playwright.create();
            browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(headless)
            );
            page = browser.newPage();
        }
    }

    // Provide page to framework
    public static Page getPage() {
        return page;
    }

    // Close everything safely
    public static void close() {
        if (page != null) {
            page.close();
            page = null;
        }
        if (browser != null) {
            browser.close();
            browser = null;
        }
        if (playwright != null) {
            playwright.close();
            playwright = null;
        }
    }
}
