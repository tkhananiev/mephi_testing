package com.tk.exam.web.tests;

import com.tk.exam.utils.Config;
import com.tk.exam.web.core.BaseWebTest;
import com.tk.exam.web.pages.HomePage;
import com.tk.exam.web.pages.StatusCodesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class StatusCodesTests extends BaseWebTest {

    @Test
    public void statusCode200_pageContainsExplanation() {
        HomePage home = new HomePage(driver, waiter);
        home.open(Config.get("web.baseUrl"));
        home.goTo("Status Codes");

        StatusCodesPage page = new StatusCodesPage(driver, waiter);
        Assert.assertEquals(page.title(), "Status Codes", "Ожидали страницу Status Codes.");

        page.openCode(200);
        Assert.assertTrue(page.contentText().contains("This page returned a 200 status code"),
                "Текст страницы 200 не содержит ожидаемого объяснения.");
    }

    @Test
    public void statusCode404_pageContainsExplanation() {
        HomePage home = new HomePage(driver, waiter);
        home.open(Config.get("web.baseUrl"));
        home.goTo("Status Codes");

        StatusCodesPage page = new StatusCodesPage(driver, waiter);
        page.openCode(404);

        Assert.assertTrue(page.contentText().contains("This page returned a 404 status code"),
                "Текст страницы 404 не содержит ожидаемого объяснения.");
    }
}
