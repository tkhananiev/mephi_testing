package com.tk.exam.web.pages;

import com.tk.exam.core.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicLoadingPage extends BasePage {
    private final By example1 = By.linkText("Example 1: Element on page that is hidden");
    private final By startBtn = By.cssSelector("#start button");
    private final By finishText = By.cssSelector("#finish h4");

    public DynamicLoadingPage(WebDriver driver, Waiter waiter) {
        super(driver, waiter);
    }

    public void openExample1() {
        waiter.clickable(example1).click();
    }

    public void start() {
        waiter.clickable(startBtn).click();
    }

    public String waitResultText() {
        return waiter.visible(finishText).getText().trim();
    }
}
