package com.automation.pages;

public class CheckoutPage extends BasePage {

    public CheckoutPage() {
        super();
    }

    public void waitForCheckoutModal() {
        waitForVisible("CheckoutPage.checkoutModal");
    }

    public boolean isCheckoutFormDisplayed() {
        return isVisible("CheckoutPage.checkoutModal");
    }

    public void enterName(String name) {
        fill("CheckoutPage.nameField", name);
    }

    public void enterCountry(String country) {
        fill("CheckoutPage.countryField", country);
    }

    public void enterCity(String city) {
        fill("CheckoutPage.cityField", city);
    }

    public void enterCreditCard(String creditCard) {
        fill("CheckoutPage.creditCardField", creditCard);
    }

    public void enterMonth(String month) {
        fill("CheckoutPage.monthField", month);
    }

    public void enterYear(String year) {
        fill("CheckoutPage.yearField", year);
    }

    public void clickPurchaseButton() {
        click("CheckoutPage.purchaseButton");
    }

    public void handleAlert() {
        page.onceDialog(dialog -> dialog.accept());
    }

    public boolean isOrderConfirmationDisplayed() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return isVisible("CheckoutPage.orderConfirmationModal");
    }

    public String getOrderConfirmationText() {
        return getText("CheckoutPage.orderConfirmationModal");
    }
}
