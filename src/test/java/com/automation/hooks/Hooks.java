package com.automation.hooks;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.automation.utils.ConfigReader;
import com.automation.utils.DriverFactory;
import com.automation.utils.ScenarioContext;
import com.automation.utils.ScreenshotUtils;
import com.microsoft.playwright.Page;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    private static final Logger logger = LoggerFactory.getLogger(Hooks.class);

    private final ScenarioContext scenarioContext;

    public Hooks(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @Before
    public void setUp(Scenario scenario) {
        logger.info("Starting scenario: {}", scenario.getName());
        scenarioContext.setScenario(scenario);

        DriverFactory.init();
        Page page = DriverFactory.getPage();

        String baseUrl = ConfigReader.get("baseUrl");
        page.navigate(baseUrl);
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        Page page = DriverFactory.getPage();
        if (page != null) {
            byte[] screenshot = ScreenshotUtils.capture(page);
            scenario.attach(screenshot, "image/png", "Step Screenshot");
        }
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                logger.error("Scenario failed: {}", scenario.getName());
            }
        } finally {
            DriverFactory.close();
            logger.info("Completed scenario: {}", scenario.getName());
        }
    }
}
