package com.tk.exam.web.pages;

import com.tk.exam.core.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By heading = By.cssSelector("h1.heading");

    public HomePage(WebDriver driver, Waiter waiter) {
        super(driver, waiter);
    }

    public void open(String baseUrl) {
        driver.get(baseUrl);
    }

    public String headingText() {
        return waiter.visible(heading).getText().trim();
    }

    public void goTo(String linkText) {
        waiter.clickable(By.linkText(linkText)).click();
    }
}
