package com.automation.pages;

public class HomePage extends BasePage {

    public HomePage() {
        super();
    }

    // ---------- User Actions ----------

    public void searchFor(String searchTerm) {
        fill("homePage.searchBox", searchTerm);
        click("homePage.searchButton");
    }

    public void clickLogo() {
        click("homePage.logo");
    }

    public void clickLogin() {
        click("homePage.loginLink");
    }

    // ---------- Page State ----------

    public boolean isLogoVisible() {
        return isVisible("homePage.logo");
    }

    public boolean isSearchBoxVisible() {
        return isVisible("homePage.searchBox");
    }

    public String getPageTitle() {
        return getTitle();
    }


    

}