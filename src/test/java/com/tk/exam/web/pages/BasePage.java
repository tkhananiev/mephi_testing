package com.tk.exam.web.pages;

import com.tk.exam.core.Waiter;
import org.openqa.selenium.WebDriver;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final Waiter waiter;

    protected BasePage(WebDriver driver, Waiter waiter) {
        this.driver = driver;
        this.waiter = waiter;
    }
}
