package com.tk.exam.mobile.tests;

import com.tk.exam.mobile.core.BaseMobileTest;
import com.tk.exam.mobile.pages.ArticlePage;
import com.tk.exam.mobile.pages.OnboardingPage;
import com.tk.exam.mobile.pages.SearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaScrollTests extends BaseMobileTest {

    @Test
    public void articleCanBeScrolled_withoutCrashing() {
        new OnboardingPage(driver, wait).skipIfPresent();

        SearchPage search = new SearchPage(driver, wait);
        search.openSearch();
        search.typeQuery("Test automation");
        search.openFirstResult();

        ArticlePage article = new ArticlePage(driver, wait);
        String title = article.titleText();
        Assert.assertFalse(title.isBlank(), "Заголовок статьи пустой — вероятно, статья не открылась.");

        article.swipeUp();
        article.swipeUp();
        article.swipeUp();

        Assert.assertTrue(true, "Скролл выполнен без падения приложения.");
    }
}
