package com.tk.exam.mobile.tests;

import com.tk.exam.mobile.core.BaseMobileTest;
import com.tk.exam.mobile.pages.OnboardingPage;
import com.tk.exam.mobile.pages.SearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaAdditionalTests extends BaseMobileTest {

    @Test
    public void searchShowsResults_forCommonQuery() {
        new OnboardingPage(driver, wait).skipIfPresent();

        SearchPage search = new SearchPage(driver, wait);
        search.openSearch();
        search.typeQuery("Java");

        Assert.assertTrue(search.hasAtLeastOneResult(),
                "Ожидали хотя бы один результат поиска по запросу 'Java'.");

        Assert.assertFalse(search.firstResultTitle().isBlank(),
                "Первый результат пустой.");
    }

    @Test
    public void searchCanBeClosed_andReturnsToExplore() {
        new OnboardingPage(driver, wait).skipIfPresent();

        SearchPage search = new SearchPage(driver, wait);
        search.openSearch();
        search.typeQuery("Appium");
        search.closeSearch();

        Assert.assertTrue(search.searchContainerVisible(),
                "Ожидали возврат на главный экран с видимым search_container.");

    }

    private boolean toggleOk(boolean v) { return v; }
}
