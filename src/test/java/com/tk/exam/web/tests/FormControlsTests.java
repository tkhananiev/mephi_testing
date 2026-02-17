package com.tk.exam.web.tests;

import com.tk.exam.utils.Config;
import com.tk.exam.web.core.BaseWebTest;
import com.tk.exam.web.pages.CheckboxesPage;
import com.tk.exam.web.pages.DropdownPage;
import com.tk.exam.web.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormControlsTests extends BaseWebTest {

    @Test
    public void checkboxCanBeToggled_andStateChanges() {
        HomePage home = new HomePage(driver, waiter);
        home.open(Config.get("web.baseUrl"));
        home.goTo("Checkboxes");

        CheckboxesPage page = new CheckboxesPage(driver, waiter);
        Assert.assertEquals(page.title(), "Checkboxes", "Ожидали страницу Checkboxes.");

        boolean before = page.isChecked(0);
        page.toggle(0);
        boolean after = page.isChecked(0);

        Assert.assertNotEquals(after, before, "Состояние checkbox не изменилось после клика.");
    }

    @Test
    public void dropdownSelect_changesSelectedOption() {
        HomePage home = new HomePage(driver, waiter);
        home.open(Config.get("web.baseUrl"));
        home.goTo("Dropdown");

        DropdownPage page = new DropdownPage(driver, waiter);
        Assert.assertEquals(page.title(), "Dropdown List", "Ожидали страницу Dropdown List.");

        page.selectByVisibleText("Option 2");
        Assert.assertEquals(page.selectedText(), "Option 2", "Выбранная опция не совпала с ожидаемой.");
    }
}
