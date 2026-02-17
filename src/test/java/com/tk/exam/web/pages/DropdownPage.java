package com.tk.exam.web.pages;

import com.tk.exam.core.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage extends BasePage {
    private final By title = By.cssSelector("h3");
    private final By dropdown = By.id("dropdown");

    public DropdownPage(WebDriver driver, Waiter waiter) {
        super(driver, waiter);
    }

    public String title() {
        return waiter.visible(title).getText().trim();
    }

    public void selectByVisibleText(String text) {
        new Select(waiter.visible(dropdown)).selectByVisibleText(text);
    }

    public String selectedText() {
        return new Select(waiter.visible(dropdown)).getFirstSelectedOption().getText().trim();
    }
}
