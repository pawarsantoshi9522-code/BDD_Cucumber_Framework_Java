package com.automation.pages;

public class CartPage extends BasePage {

    public CartPage() {
        super();
    }

    public void clickCartLink() {
        click("CartPage.cartLink");
    }

    public boolean isCartPageLoaded() {
        return isVisible("CartPage.cartLink");
    }
}
