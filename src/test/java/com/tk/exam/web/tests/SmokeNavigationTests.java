package com.tk.exam.web.tests;

import com.tk.exam.utils.Config;
import com.tk.exam.web.core.BaseWebTest;
import com.tk.exam.web.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SmokeNavigationTests extends BaseWebTest {

    @Test
    public void homePageLoads_andHasExpectedHeading() {
        HomePage home = new HomePage(driver, waiter);
        home.open(Config.get("web.baseUrl"));

        Assert.assertEquals(
                home.headingText(),
                "Welcome to the-internet",
                "Главный заголовок неожиданно изменился."
        );
    }

    @Test
    public void navigationToCheckboxes_opensCorrectUrl() {
        HomePage home = new HomePage(driver, waiter);
        home.open(Config.get("web.baseUrl"));
        home.goTo("Checkboxes");

        Assert.assertTrue(driver.getCurrentUrl().contains("/checkboxes"),
                "Ожидали URL содержащий /checkboxes, но получили: " + driver.getCurrentUrl());
    }
}
