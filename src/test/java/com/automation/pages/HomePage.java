package com.automation.pages;

public class HomePage extends BasePage {

    public void open(String url) {
        page.navigate(url);
    }

    public void clickHome() {
        click("HomePage.home");
    }

    public void clickLaptops() {
        click("HomePage.laptops");
    }

    public void clickPhones() {
        click("HomePage.phones");
    }

    public void clickMonitors() {
        click("HomePage.monitors");
    }

    public boolean isHomePageDisplayed() {
        return isVisible("HomePage.home");
    }

    public void selectProduct(String productName) {
        String locator = "h4 a:has-text('" + productName + "')";
        page.click(locator);
    }
}
