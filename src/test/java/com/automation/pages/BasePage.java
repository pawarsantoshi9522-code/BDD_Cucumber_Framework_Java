package com.automation.pages;

import com.automation.utils.DriverFactory;
import com.automation.utils.LocatorReader;
import com.microsoft.playwright.Page;

public abstract class BasePage {

    protected Page page;

    protected BasePage() {
        this.page = DriverFactory.getPage();
    }

    // ---------- Core Actions ----------

    protected void click(String locatorKey) {
        page.click(resolve(locatorKey));
    }

    protected void fill(String locatorKey, String value) {
        page.fill(resolve(locatorKey), value);
    }

    protected String getText(String locatorKey) {
        return page.textContent(resolve(locatorKey));
    }

    protected boolean isVisible(String locatorKey) {
        return page.isVisible(resolve(locatorKey));
    }

    protected void waitForVisible(String locatorKey) {
        page.waitForSelector(resolve(locatorKey));
    }

    // ---------- Navigation ----------

    protected void navigateTo(String url) {
        page.navigate(url);
    }

    protected String getTitle() {
        return page.title();
    }

    protected String getCurrentUrl() {
        return page.url();
    }

    // ---------- Helper ----------

    private String resolve(String locatorKey) {
        return LocatorReader.get(locatorKey);
    }
    protected String getValue(String locatorKey) {
    return page.inputValue(resolve(locatorKey));
}

}
