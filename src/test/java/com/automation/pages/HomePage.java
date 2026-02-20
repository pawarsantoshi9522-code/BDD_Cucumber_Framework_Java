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

    public void selectProduct(String productName) {
        page.click("text=" + productName);
    }
}
