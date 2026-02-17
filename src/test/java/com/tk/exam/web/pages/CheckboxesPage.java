package com.tk.exam.web.pages;

import com.tk.exam.core.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckboxesPage extends BasePage {
    private final By title = By.cssSelector("h3");
    private final By checkboxes = By.cssSelector("#checkboxes input[type='checkbox']");

    public CheckboxesPage(WebDriver driver, Waiter waiter) {
        super(driver, waiter);
    }

    public String title() {
        return waiter.visible(title).getText().trim();
    }

    public boolean isChecked(int indexZeroBased) {
        List<WebElement> all = driver.findElements(checkboxes);
        return all.get(indexZeroBased).isSelected();
    }

    public void toggle(int indexZeroBased) {
        List<WebElement> all = driver.findElements(checkboxes);
        all.get(indexZeroBased).click();
    }
}
