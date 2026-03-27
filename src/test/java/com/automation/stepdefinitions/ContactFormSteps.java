package com.automation.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.automation.pages.ContactPage;
import org.testng.Assert;

public class ContactFormSteps {
    private ContactPage contactPage = new ContactPage();

    @When("User clicks on {string} link")
    public void userClicksOnLink(String link) {
        switch (link) {
            case "Contact":
                contactPage.clickContact();
                break;
            default:
                throw new IllegalArgumentException("No action defined for link: " + link);
        }
    }

    @Then("the Contact Modal Popup is visible")
    public void theContactModalPopupIsVisible() {
        // Wait for the contact modal popup to be visible
        contactPage.waitForVisible("ContactPage.modal_title_new_message");
        Assert.assertTrue(contactPage.isContactModalPopupDisplayed(), "Semantic Error: Contact Modal Popup is not visible");
    }

    @When("User enter {string} in contact email field")
    public void userEnterInContactEmailField(String email) {
        contactPage.enterContactEmail(email);
    }

    @Then("the Contact Email contains {string}")
    public void theContactEmailContains(String expectedEmail) {
        Assert.assertEquals(contactPage.getContactEmailValue(), expectedEmail, "Semantic Error: Contact Email value mismatch");
    }

    @When("User enter {string} in contact name field")
    public void userEnterInContactNameField(String name) {
        contactPage.enterContactName(name);
    }

    @Then("the Contact Name contains {string}")
    public void theContactNameContains(String expectedName) {
        Assert.assertEquals(contactPage.getContactNameValue(), expectedName, "Semantic Error: Contact Name value mismatch");
    }

    @When("User enter {string} in message field")
    public void userEnterInMessageField(String message) {
        contactPage.enterMessage(message);
    }

    @Then("the Message contains {string}")
    public void theMessageContains(String expectedMessage) {
        Assert.assertEquals(contactPage.getMessageValue(), expectedMessage, "Semantic Error: Message value mismatch");
    }

    @When("User clicks on {string} button")
    public void userClicksOnButton(String button) {
        switch (button) {
            case "Send message":
                contactPage.clickSendMessage();
                break;
            default:
                throw new IllegalArgumentException("No action defined for button: " + button);
        }
    }

    @Then("the DemoBlaze Home Page is visible")
    public void theDemoBlazeHomePageIsVisible() {
        // Wait for the DemoBlaze home page to be visible
        contactPage.waitForVisible("ContactPage.home");
        Assert.assertTrue(contactPage.isDemoblazeHomePageDisplayed(), "Semantic Error: DemoBlaze Home Page is not visible");
    }
}
