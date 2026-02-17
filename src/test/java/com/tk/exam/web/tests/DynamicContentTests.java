package com.tk.exam.web.tests;

import com.tk.exam.utils.Config;
import com.tk.exam.web.core.BaseWebTest;
import com.tk.exam.web.pages.DynamicLoadingPage;
import com.tk.exam.web.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicContentTests extends BaseWebTest {

    @Test
    public void dynamicLoadingExample1_showsHelloWorldAfterStart() {
        HomePage home = new HomePage(driver, waiter);
        home.open(Config.get("web.baseUrl"));
        home.goTo("Dynamic Loading");

        DynamicLoadingPage page = new DynamicLoadingPage(driver, waiter);
        page.openExample1();
        page.start();

        Assert.assertEquals(page.waitResultText(), "Hello World!", "Ожидали 'Hello World!' после загрузки.");
    }
}
