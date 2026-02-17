package com.tk.exam.mobile.core;

import com.tk.exam.utils.Config;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public abstract class BaseMobileTest {
    protected AndroidDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod(alwaysRun = true)
    public void setUpMobile() {
        Config.loadOnce();
        driver = MobileDriverFactory.createAndroid();
        int timeout = Config.getInt("mobile.timeoutSeconds", 15);
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownMobile() {
        if (driver != null) driver.quit();
    }
}
