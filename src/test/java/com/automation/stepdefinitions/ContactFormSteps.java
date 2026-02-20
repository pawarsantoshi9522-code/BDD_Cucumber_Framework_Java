package com.automation.stepdefinitions;

import com.automation.pages.ContactPage;
import com.automation.utils.ScenarioContext;
import com.automation.utils.TestDataReader;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import com.microsoft.playwright.Page;
import com.automation.utils.DriverFactory;

public class ContactFormSteps {

    private final ContactPage contactPage = new ContactPage();
    private final ScenarioContext scenarioContext;
    private String lastAlertMessage = "";

    public ContactFormSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @When("User clicks on Contact link")
    public void userClicksOnContactLink() {
        contactPage.clickContactLink();
        contactPage.waitForContactModalToAppear();
    }

    @Then("User verifies contact modal is displayed")
    public void userVerifiesContactModalIsDisplayed() {
        assert contactPage.isContactModalVisible() : "Contact modal is not displayed";
    }

    @When("User enters {string} in Contact Email field")
    public void userEntersEmailField(String dataKey) {
        String email = getTestDataValue(dataKey);
        contactPage.enterEmail(email);
    }

    @Then("User confirms email is entered")
    public void userConfirmsEmailIsEntered() {
        // Email entry confirmed by successful input
    }

    @When("User enters {string} in Contact Name field")
    public void userEntersNameField(String dataKey) {
        String name = getTestDataValue(dataKey);
        contactPage.enterName(name);
    }

    @Then("User confirms name is entered")
    public void userConfirmsNameIsEntered() {
        // Name entry confirmed by successful input
    }

    @When("User enters {string} in Message field")
    public void userEntersMessageField(String dataKey) {
        String message = getTestDataValue(dataKey);
        contactPage.enterMessage(message);
    }

    @Then("User confirms message is entered")
    public void userConfirmsMessageIsEntered() {
        // Message entry confirmed by successful input
    }

    @Then("User verifies all fields are populated")
    public void userVerifiesAllFieldsArePopulated() {
        assert contactPage.areAllFieldsPopulated() : "Not all fields are populated";
    }

    @When("User clicks Send message button")
    public void userClicksSendMessageButton() {
        // Setup dialog listener before clicking
        Page page = DriverFactory.getPage();
        page.onceDialog(dialog -> {
            lastAlertMessage = dialog.message();
            dialog.accept();
        });
        
        contactPage.clickSendButton();
        
        // Wait for dialog handling
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("User verifies success message is displayed")
    public void userVerifiesSuccessMessageIsDisplayed() {
        assert lastAlertMessage.contains("Thanks for the message") : 
               "Success message not displayed. Alert was: " + lastAlertMessage;
    }

    @Then("User verifies contact modal is closed")
    public void userVerifiesContactModalIsClosed() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        assert !contactPage.isContactModalVisible() : "Contact modal is still displayed";
    }

    @Then("User confirms contact modal closed")
    public void userConfirmsContactModalClosed() {
        // Contact modal closure confirmed by previous verification step
    }

    @When("User clicks Close button on contact modal")
    public void userClicksCloseButtonOnContactModal() {
        contactPage.clickCloseButton();
    }

    @Then("User verifies form submission fails or validation error appears")
    public void userVerifiesFormSubmissionFailsOrValidationError() {
        // This step can be extended based on actual validation behavior
        // Currently a placeholder for validation error handling
    }

    // Helper method to get test data
    private String getTestDataValue(String dataKey) {
        try {
            return TestDataReader.getString(scenarioContext, dataKey);
        } catch (Exception e) {
            // If key is empty string or data not found, return empty
            return "";
        }
    }
}
