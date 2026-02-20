package com.automation.utils;

import com.microsoft.playwright.Page;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

    private static final String SCREENSHOT_DIR = "target/screenshots";
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmssSSS");

    private ScreenshotUtils() {
        // utility class
    }

    // For reports (Cucumber, Allure, etc.)
    public static byte[] capture(Page page) {
        return page.screenshot();
    }

    // Optional: save screenshot to file
    public static Path save(Page page, String name) {
        try {
            Path dir = Paths.get(SCREENSHOT_DIR);
            Files.createDirectories(dir);

            String filename = sanitize(name) + "_" +
                    LocalDateTime.now().format(FORMATTER) + ".png";

            Path path = dir.resolve(filename);
            page.screenshot(new Page.ScreenshotOptions().setPath(path));
            return path;

        } catch (Exception e) {
            throw new RuntimeException("Failed to save screenshot", e);
        }
    }

    private static String sanitize(String name) {
        return name.replaceAll("[^a-zA-Z0-9._-]", "_");
    }
}
