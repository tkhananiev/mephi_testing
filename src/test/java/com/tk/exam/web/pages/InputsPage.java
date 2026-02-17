package com.tk.exam.web.pages;

import com.tk.exam.core.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class InputsPage extends BasePage {
    private final By title = By.cssSelector("h3");
    private final By input = By.cssSelector("input[type='number']");

    public InputsPage(WebDriver driver, Waiter waiter) {
        super(driver, waiter);
    }

    public String title() {
        return waiter.visible(title).getText().trim();
    }

    public void setValue(String value) {
        var el = waiter.visible(input);
        el.click();
        el.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        el.sendKeys(Keys.DELETE);
        el.sendKeys(value);
    }

    public String value() {
        return waiter.visible(input).getAttribute("value");
    }
}
