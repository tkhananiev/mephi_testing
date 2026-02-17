package com.tk.exam.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class MobileBasePage {
    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    protected MobileBasePage(AndroidDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }
}
