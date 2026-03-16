package com.automation.stepdefinitions;

import com.automation.pages.ContactPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class ContactFormSteps {
    private ContactPage contactPage = new ContactPage();

    @When("User clicks on {string} link")
    public void userClicksOnLink(String linkName) {
        switch (linkName) {
            case "Contact":
                contactPage.clickContact();
                break;
            default:
                throw new UnsupportedOperationException("Link not supported: " + linkName);
        }
    }

    @Then("the Contact Modal Popup is visible")
    public void theContactModalPopupIsVisible() {
        contactPage.waitForVisible("ContactPage.contactModalPopup");
        Assert.assertTrue(contactPage.isContactModalPopupDisplayed(), "Semantic Error: Contact Modal Popup is not visible");
    }

    @When("User enter {string} in contact email field")
    public void userEnterInContactEmailField(String email) {
        contactPage.enterContactEmail(email);
    }

    @Then("the Contact Email contains {string}")
    public void theContactEmailContains(String expectedEmail) {
        Assert.assertEquals(contactPage.getContactEmailValue(), expectedEmail, "Semantic Error: Contact Email content mismatch");
    }

    @When("User enter {string} in contact name field")
    public void userEnterInContactNameField(String name) {
        contactPage.enterContactName(name);
    }

    @Then("the Contact Name contains {string}")
    public void theContactNameContains(String expectedName) {
        Assert.assertEquals(contactPage.getContactNameValue(), expectedName, "Semantic Error: Contact Name content mismatch");
    }

    @When("User enter {string} in message field")
    public void userEnterInMessageField(String message) {
        contactPage.enterMessage(message);
    }

    @Then("the Message contains {string}")
    public void theMessageContains(String expectedMessage) {
        Assert.assertEquals(contactPage.getMessageValue(), expectedMessage, "Semantic Error: Message content mismatch");
    }

    @When("User clicks on {string} button")
    public void userClicksOnButton(String buttonName) {
        switch (buttonName) {
            case "Send message":
                contactPage.clickSendMessage();
                break;
            default:
                throw new UnsupportedOperationException("Button not supported: " + buttonName);
        }
    }

    @Then("the Contact Modal Popup is not visible")
    public void theContactModalPopupIsNotVisible() {
        contactPage.waitForVisible("ContactPage.contactModalPopup");
        Assert.assertTrue(contactPage.isContactModalPopupNotDisplayed(), "Semantic Error: Contact Modal Popup is still visible");
    }

    @Then("the DemoBlaze Home Page is visible")
    public void theDemoBlazeHomePageIsVisible() {
        contactPage.waitForVisible("ContactPage.demoblazeHomePage");
        Assert.assertTrue(contactPage.isDemoblazeHomePageDisplayed(), "Semantic Error: DemoBlaze Home Page is not visible");
    }
}
