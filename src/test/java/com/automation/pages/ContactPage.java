package com.automation.pages;


public class ContactPage extends BasePage {

    public void clickContactLink() {
        click("ContactPage.contactLink");
    }

    public void waitForContactModalToAppear() {
        waitForVisible("ContactPage.contactModal");
    }

    public void enterEmail(String email) {
        fill("ContactPage.contactEmailField", email);
    }

    public void enterName(String name) {
        fill("ContactPage.contactNameField", name);
    }

    public void enterMessage(String message) {
        fill("ContactPage.messageField", message);
    }

    public void clickSendButton() {
        click("ContactPage.sendMessageButton");
    }

    public void clickCloseButton() {
        click("ContactPage.closeButton");
    }

    public boolean isContactModalVisible() {
        return isVisible("ContactPage.contactModal");
    }

    public boolean areAllFieldsPopulated() {
        String email = getValue("ContactPage.contactEmailField");
        String name = getValue("ContactPage.contactNameField");
        String message = getValue("ContactPage.messageField");
        return email != null && !email.isEmpty() && 
               name != null && !name.isEmpty() && 
               message != null && !message.isEmpty();
    }

    public boolean isSuccessAlertPresent() {
        try {
            waitForVisible("ContactPage.successAlert");
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void handleSuccessAlert() {
        page.onceDialog(dialog -> {
            dialog.accept();
        });
    }
}
