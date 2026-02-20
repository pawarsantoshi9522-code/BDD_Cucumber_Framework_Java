package com.automation.pages;

public class CartPage extends BasePage {

    public CartPage() {
        super();
    }

    public void clickCartLink() {
        click("CartPage.cartLink");
    }

    public boolean isCartPageLoaded() {
        return isVisible("CartPage.cartTable");
    }

    public String getProductName() {
        return getText("CartPage.productName");
    }

    public String getProductPrice() {
        return getText("CartPage.productPrice");
    }

    public String getCartTotal() {
        return getText("CartPage.cartTotal");
    }

    public void clickPlaceOrderButton() {
        click("CartPage.placeOrderButton");
    }

    public boolean isProductInCart(String productName) {
        String cartProduct = getProductName();
        return cartProduct != null && cartProduct.toLowerCase().contains(productName.toLowerCase());
    }
}
