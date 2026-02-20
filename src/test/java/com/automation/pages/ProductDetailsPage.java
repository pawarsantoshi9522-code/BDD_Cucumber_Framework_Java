package com.automation.pages;

public class ProductDetailsPage extends BasePage {

    private String alertText;

    public boolean isProductPageLoaded() {
        return isVisible("productDetailsPage.productTitle");
    }

    public boolean isProductInfoVisible() {
        return isVisible("productDetailsPage.productTitle")
                && isVisible("productDetailsPage.productPrice");
    }

    public String getProductName() {
        return getText("productDetailsPage.productTitle");
    }

    public String getProductPrice() {
        return getText("productDetailsPage.productPrice");
    }

    public void clickAddToCart() {
        page.onceDialog(dialog -> {
            alertText = dialog.message();
            dialog.accept();
        });
        click("productDetailsPage.addToCartButton");
    }

    public String getAlertText() {
        return alertText;
    }

    public void acceptAlert() {
        // already accepted via dialog handler
    }
}
