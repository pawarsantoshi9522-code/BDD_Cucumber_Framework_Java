package com.automation.utils;

import io.cucumber.java.Scenario;

public class ScenarioContext {

    private Scenario scenario;

    public void setScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    // Returns scenario name e.g. "Add a single product to the cart and verify cart entry"
    public String getScenarioName() {
        return scenario.getName();
    }

    // Derives feature file name from URI e.g. "classpath:features/add_to_cart.feature" -> "add_to_cart"
    public String getFeatureFileName() {
        String uri = scenario.getUri().toString();
        String fileName = uri.substring(uri.lastIndexOf('/') + 1);
        return fileName.replace(".feature", "");
    }
}
