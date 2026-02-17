package com.tk.exam.web.tests;

import com.tk.exam.utils.Config;
import com.tk.exam.web.core.BaseWebTest;
import com.tk.exam.web.pages.AlertsPage;
import com.tk.exam.web.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertsTests extends BaseWebTest {

    @Test
    public void jsAlert_canBeAccepted_andResultIsShown() {
        HomePage home = new HomePage(driver, waiter);
        home.open(Config.get("web.baseUrl"));
        home.goTo("JavaScript Alerts");

        AlertsPage page = new AlertsPage(driver, waiter);
        Assert.assertEquals(page.title(), "JavaScript Alerts", "Ожидали страницу JavaScript Alerts.");

        page.clickJsAlert();
        driver.switchTo().alert().accept();

        Assert.assertEquals(page.resultText(), "You successfully clicked an alert", "Неверный result-текст после alert.");
    }

    @Test
    public void jsConfirm_canBeDismissed_andResultIsShown() {
        HomePage home = new HomePage(driver, waiter);
        home.open(Config.get("web.baseUrl"));
        home.goTo("JavaScript Alerts");

        AlertsPage page = new AlertsPage(driver, waiter);
        page.clickJsConfirm();
        driver.switchTo().alert().dismiss();

        Assert.assertEquals(page.resultText(), "You clicked: Cancel", "Неверный result-текст после dismiss confirm.");
    }
}
