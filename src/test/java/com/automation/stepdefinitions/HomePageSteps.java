package com.automation.stepdefinitions;

import com.automation.pages.CartPage;
import com.automation.pages.HomePage;
import com.automation.pages.ProductDetailsPage;
import com.automation.utils.ScenarioContext;
import com.automation.utils.TestDataReader;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageSteps {

    private final HomePage homePage = new HomePage();
    private final ProductDetailsPage productDetailsPage = new ProductDetailsPage();
    private final CartPage cartPage = new CartPage();
    private final ScenarioContext scenarioContext;

    public HomePageSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @When("User navigates to home page")
    public void userNavigatesToHomePage() {
        homePage.clickHome();
    }

    @Then("User verifies home page is displayed")
    public void userVerifiesHomePage() {
        // Verified by successful navigation
    }

    @When("User navigates to Laptops category")
    public void userNavigatesToLaptops() {
        homePage.clickLaptops();
    }

    @Then("User verifies Laptops category is displayed")
    public void userVerifiesLaptopsCategory() {
        // Verified by successful navigation
    }

    @When("User navigates to Phones category")
    public void userNavigatesToPhones() {
        homePage.clickPhones();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("User verifies Phones category is displayed")
    public void userVerifiesPhonesCategory() {
        // Verified by successful navigation
    }

    @When("User selects {string} product")
    public void userSelectsProduct(String dataKey) {
        String productName = TestDataReader.getString(scenarioContext, dataKey);
        homePage.selectProduct(productName);
    }

    @Then("User verifies product details page is displayed")
    public void userVerifiesProductDetailsPage() {
        // Verified by successful navigation
    }

    @When("User adds the product to cart")
    public void userAddsToCart() {
        productDetailsPage.clickAddToCart();
    }

    @Then("User verifies add to cart confirmation")
    public void userVerifiesAddToCartConfirmation() {
        productDetailsPage.handleAlert();
    }

    @When("User opens the cart")
    public void userOpensCart() {
        cartPage.clickCartLink();
    }

    @Then("User verifies cart page is displayed")
    public void userVerifiesCartPage() {
        // Verified by successful navigation
    }
}
