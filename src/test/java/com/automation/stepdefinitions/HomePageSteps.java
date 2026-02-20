package com.automation.stepdefinitions;

import com.automation.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class HomePageSteps {

    private final HomePage homePage = new HomePage();

    @Given("I am on the home page")
    public void iAmOnTheHomePage() {
        // Navigation is handled in Hooks
        assertThat(homePage.isLogoVisible()).isTrue();
    }

    @When("I search for {string}")
    public void iSearchFor(String searchTerm) {
        homePage.searchFor(searchTerm);
    }

    @When("I click on the logo")
    public void iClickOnTheLogo() {
        homePage.clickLogo();
    }

    @When("I click on login")
    public void iClickOnLogin() {
        homePage.clickLogin();
    }

    @Then("I should see the logo")
    public void iShouldSeeTheLogo() {
        assertThat(homePage.isLogoVisible()).isTrue();
    }

    @Then("I should see the search box")
    public void iShouldSeeTheSearchBox() {
        assertThat(homePage.isSearchBoxVisible()).isTrue();
    }

    @Then("the page title should contain {string}")
    public void thePageTitleShouldContain(String expectedTitle) {
        assertThat(homePage.getPageTitle())
                .containsIgnoringCase(expectedTitle);
    }
}
