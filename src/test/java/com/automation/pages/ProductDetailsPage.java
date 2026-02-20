package com.automation.pages;

public class ProductDetailsPage extends BasePage {

    public ProductDetailsPage() {
        super();
    }

    public void clickProduct() {
        click("ProductDetailsPage.productName");
    }

    public void clickAddToCart() {
        click("ProductDetailsPage.addToCartButton");
    }

    public void handleAlert() {
        page.onceDialog(dialog -> dialog.accept());
    }

    public String getProductPrice() {
        return getText("ProductDetailsPage.productPrice");
    }

    public boolean isProductDetailsDisplayed() {
        return isVisible("ProductDetailsPage.addToCartButton");
    }

    public String getProductName() {
        return getText("ProductDetailsPage.productName");
    }
}
