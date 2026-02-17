package com.tk.exam.web.tests;

import com.tk.exam.utils.Config;
import com.tk.exam.web.core.BaseWebTest;
import com.tk.exam.web.pages.HomePage;
import com.tk.exam.web.pages.InputsPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class InputsDataDrivenTests extends BaseWebTest {

    @DataProvider(name = "numbers")
    public Object[][] numbers() {
        return new Object[][]{
                {"0"},
                {"17"},
                {"-42"},
                {"9999"}
        };
    }

    @Test(dataProvider = "numbers")
    public void inputs_acceptsNumberAndKeepsIt(String number) {
        HomePage home = new HomePage(driver, waiter);
        home.open(Config.get("web.baseUrl"));
        home.goTo("Inputs");

        InputsPage page = new InputsPage(driver, waiter);
        Assert.assertEquals(page.title(), "Inputs", "Ожидали страницу Inputs.");

        page.setValue(number);
        Assert.assertEquals(page.value(), number, "Значение поля не совпало с ожидаемым.");
    }
}
