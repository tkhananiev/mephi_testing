package com.tk.exam.web.core;

import com.tk.exam.core.Waiter;
import com.tk.exam.core.WebDriverFactory;
import com.tk.exam.utils.Config;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public abstract class BaseWebTest {
    protected WebDriver driver;
    protected Waiter waiter;

    @BeforeMethod(alwaysRun = true)
    public void setUpWeb() {
        Config.loadOnce();
        driver = WebDriverFactory.create();
        int timeout = Config.getInt("web.timeoutSeconds", 10);
        waiter = new Waiter(driver, Duration.ofSeconds(timeout));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownWeb() {
        if (driver != null) driver.quit();
    }
}
