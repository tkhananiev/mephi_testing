package com.tk.exam.web.pages;

import com.tk.exam.core.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class StatusCodesPage extends BasePage {
    private final By title = By.cssSelector("h3");
    private final By content = By.id("content");

    private By codeLink(int code) {
        return By.linkText(String.valueOf(code));
    }

    public StatusCodesPage(WebDriver driver, Waiter waiter) {
        super(driver, waiter);
    }

    public String title() {
        return waiter.visible(title).getText().trim();
    }

    public void openCode(int code) {
        waiter.clickable(codeLink(code)).click();
    }

    public String contentText() {
        return waiter.visible(content).getText();
    }
}
