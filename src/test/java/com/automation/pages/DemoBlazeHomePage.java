package com.automation.pages;

public class DemoBlazeHomePage extends BasePage {

    public void open(String url) {
        page.navigate(url);
    }

    public boolean isHomePageLoaded() {
        return isVisible("homePage.navbarBrand")
                && isVisible("homePage.categoriesSection");
    }

    public boolean isProductCatalogVisible() {
        return isVisible("homePage.productCatalog");
    }

    public void openProduct(String productName) {
        click("homePage.phonesCategory");
        click("homePage.samsungGalaxyS6Link");
    }

    public void goToCart() {
        click("homePage.cartLink");
    }
}
