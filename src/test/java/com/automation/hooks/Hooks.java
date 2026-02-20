package com.automation.hooks;

import com.automation.utils.ConfigReader;
import com.automation.utils.DriverFactory;
import com.automation.utils.ScreenshotUtils;
import com.microsoft.playwright.Page;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Hooks {

    private static final Logger logger = LoggerFactory.getLogger(Hooks.class);

    @Before
    public void setUp(Scenario scenario) {
        logger.info("Starting scenario: {}", scenario.getName());

        DriverFactory.init();
        Page page = DriverFactory.getPage();

        String baseUrl = ConfigReader.get("baseUrl");
        page.navigate(baseUrl);
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                logger.error("Scenario failed: {}", scenario.getName());

                byte[] screenshot = ScreenshotUtils.capture(
                        DriverFactory.getPage()
                );
                scenario.attach(screenshot, "image/png", "Failure Screenshot");
            }
        } finally {
            DriverFactory.close();
            logger.info("Completed scenario: {}", scenario.getName());
        }
    }
}
