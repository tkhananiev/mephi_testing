package com.tk.exam.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage extends MobileBasePage {

    private final By searchContainer = By.id("org.wikipedia:id/search_container");
    private final By searchSrcText = By.id("org.wikipedia:id/search_src_text");
    private final By firstResultTitle = By.id("org.wikipedia:id/page_list_item_title");
    private final By closeSearchBtn = By.id("org.wikipedia:id/search_close_btn");

    public SearchPage(AndroidDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void openSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchContainer)).click();
    }

    public void typeQuery(String q) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchSrcText)).sendKeys(q);
    }

    public boolean hasAtLeastOneResult() {
        return !driver.findElements(firstResultTitle).isEmpty();
    }

    public String firstResultTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstResultTitle)).getText().trim();
    }

    public void openFirstResult() {
        wait.until(ExpectedConditions.elementToBeClickable(firstResultTitle)).click();
    }

    public void closeSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(closeSearchBtn)).click();
    }

    public boolean searchContainerVisible() {
        return !driver.findElements(searchContainer).isEmpty();
    }
}
