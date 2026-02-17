package com.tk.exam.web.pages;

import com.tk.exam.core.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertsPage extends BasePage {
    private final By title = By.cssSelector("h3");
    private final By jsAlertBtn = By.cssSelector("button[onclick='jsAlert()']");
    private final By jsConfirmBtn = By.cssSelector("button[onclick='jsConfirm()']");
    private final By result = By.id("result");

    public AlertsPage(WebDriver driver, Waiter waiter) {
        super(driver, waiter);
    }

    public String title() {
        return waiter.visible(title).getText().trim();
    }

    public void clickJsAlert() {
        waiter.clickable(jsAlertBtn).click();
    }

    public void clickJsConfirm() {
        waiter.clickable(jsConfirmBtn).click();
    }

    public String resultText() {
        return waiter.visible(result).getText().trim();
    }
}
