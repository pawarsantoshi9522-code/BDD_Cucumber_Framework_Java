package com.automation.stepdefinitions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import com.automation.pages.ContactPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ContactFormSteps {
    private ContactPage contactPage = new ContactPage();

    @When("User clicks on {string} link")
    public void userClicksOnLink(String linkText) {
        switch (linkText) {
            case "Contact":
                contactPage.clickContact();
                break;
            default:
                throw new IllegalArgumentException("Unexpected link text: " + linkText);
        }
    }

    @Then("the Contact Modal Popup is visible")
    public void theContactModalPopupIsVisible() {
        contactPage.waitForVisible("ContactPage.modal_title_new_message");
        assertTrue(contactPage.isContactModalPopupDisplayed(), "Semantic Error: Contact Modal Popup is not visible");
    }

    @When("User enter {string} in contact email field")
    public void userEnterInContactEmailField(String email) {
        contactPage.enterContactEmail(email);
    }

    @Then("the Contact Email equals {string}")
    public void theContactEmailEquals(String expectedEmail) {
        assertEquals(contactPage.getContactEmailValue(), expectedEmail, "Semantic Error: Contact Email does not match");
    }

    @When("User enter {string} in contact name field")
    public void userEnterInContactNameField(String name) {
        contactPage.enterContactName(name);
    }

    @Then("the Contact Name equals {string}")
    public void theContactNameEquals(String expectedName) {
        assertEquals(contactPage.getContactNameValue(), expectedName, "Semantic Error: Contact Name does not match");
    }

    @When("User enter {string} in message field")
    public void userEnterInMessageField(String message) {
        contactPage.enterMessage(message);
    }

    @Then("the Message equals {string}")
    public void theMessageEquals(String expectedMessage) {
        assertEquals(contactPage.getMessageValue(), expectedMessage, "Semantic Error: Message does not match");
    }

    @When("User clicks on {string} button")
    public void userClicksOnButton(String buttonText) {
        switch (buttonText) {
            case "Send message":
                contactPage.clickSendMessage();
                break;
            default:
                throw new IllegalArgumentException("Unexpected button text: " + buttonText);
        }
    }

    @Then("the Demoblaze Home Page is visible")
    public void theDemoblazeHomePageIsVisible() {
        contactPage.waitForVisible("ContactPage.home");
        assertTrue(contactPage.isDemoblazeHomePageDisplayed(), "Semantic Error: Demoblaze Home Page is not visible");
    }
}
