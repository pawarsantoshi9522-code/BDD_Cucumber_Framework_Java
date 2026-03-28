package com.automation.stepdefinitions;

import com.automation.pages.ContactPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class SubmitContactFormSteps {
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
        Assert.assertTrue(contactPage.isContactModalPopupDisplayed(), "Semantic Error: Contact Modal Popup is not visible");
    }

    @When("User enter {string} in contact email field")
    public void userEnterInContactEmailField(String email) {
        contactPage.enterContactEmail(email);
    }

    @Then("the Contact Email equals {string}")
    public void theContactEmailEquals(String expectedEmail) {
        Assert.assertEquals(contactPage.getContactEmailValue(), expectedEmail, "Semantic Error: Contact Email mismatch");
    }

    @When("User enter {string} in contact name field")
    public void userEnterInContactNameField(String name) {
        contactPage.enterContactName(name);
    }

    @Then("the Contact Name equals {string}")
    public void theContactNameEquals(String expectedName) {
        Assert.assertEquals(contactPage.getContactNameValue(), expectedName, "Semantic Error: Contact Name mismatch");
    }

    @When("User enter {string} in message field")
    public void userEnterInMessageField(String message) {
        contactPage.enterMessage(message);
    }

    @Then("the Message equals {string}")
    public void theMessageEquals(String expectedMessage) {
        Assert.assertEquals(contactPage.getMessageValue(), expectedMessage, "Semantic Error: Message content mismatch");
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

    @Then("the DemoBlaze Home Page is visible")
    public void theDemoBlazeHomePageIsVisible() {
        contactPage.waitForVisible("ContactPage.home");
        Assert.assertTrue(contactPage.isDemoblazeHomePageDisplayed(), "Semantic Error: DemoBlaze Home Page is not visible");
    }
}
