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
}
