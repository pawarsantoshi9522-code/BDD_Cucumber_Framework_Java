package com.automation.pages;

public class ContactPage extends BasePage {

    public ContactPage() {
        super();
    }

    private static String _lastAlertMessage = "";

    public void clickContact() {
        click("ContactPage.contact");
    }

    public boolean isContactModalPopupDisplayed() {
        return isVisible("ContactPage.contactModalPopup");
    }

    public void enterContactEmail(String value) {
        fill("ContactPage.contactEmail", value);
    }

    public String getContactEmailValue() {
        return getValue("ContactPage.contactEmail");
    }

    public void enterContactName(String value) {
        fill("ContactPage.contactName", value);
    }

    public String getContactNameValue() {
        return getValue("ContactPage.contactName");
    }

    public void enterMessage(String value) {
        fill("ContactPage.message", value);
    }

    public String getMessageValue() {
        return getValue("ContactPage.message");
    }

    public void clickSendMessage() {
        _lastAlertMessage = "";

        page.onceDialog(dialog -> {

            _lastAlertMessage = dialog.message();

            dialog.accept();

        });

        click("ContactPage.sendMessage");
    }

    public boolean isContactModalPopupNotDisplayed() {
        return !isVisible("ContactPage.contactModalPopup");
    }

    public boolean isDemoblazeHomePageDisplayed() {
        return isVisible("ContactPage.demoblazeHomePage");
    }

    public String getAlertText() {
        return _lastAlertMessage;
    }

    public void acceptAlert() {
        // Dialog already handled by onceDialog listener in step definition
    }

    public void dismissAlert() {
        // Dialog already handled by onceDialog listener in step definition
    }

    public void waitForVisible() {
        // TODO: implement waitForVisible
    }
}
