package com.tk.exam.mobile.tests;

import com.tk.exam.mobile.core.BaseMobileTest;
import com.tk.exam.mobile.pages.ArticlePage;
import com.tk.exam.mobile.pages.OnboardingPage;
import com.tk.exam.mobile.pages.SearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaSearchTests extends BaseMobileTest {

    @Test
    public void searchOpensArticle_andTitleLooksRelevant() {
        new OnboardingPage(driver, wait).skipIfPresent();

        SearchPage search = new SearchPage(driver, wait);
        search.openSearch();
        search.typeQuery("Selenium (software)");
        search.openFirstResult();

        ArticlePage article = new ArticlePage(driver, wait);
        String title = article.titleText();

        Assert.assertTrue(title.toLowerCase().contains("selenium"),
                "Ожидали, что заголовок содержит 'selenium', но получили: " + title);
    }
}
