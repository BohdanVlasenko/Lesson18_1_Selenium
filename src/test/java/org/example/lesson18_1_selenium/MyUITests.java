package org.example.lesson18_1_selenium;

import org.example.lesson18_1_selenium.pageobjects.WikiArticlePage;
import org.example.lesson18_1_selenium.pageobjects.WikiMainPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Objects;

public class MyUITests extends BaseTest {

    private final String BASE_URL = "https://www.wikipedia.org";
    private final String SEARCH_TEXT = "Selenium";

    private WikiMainPage wikiMainPage;
    private WikiArticlePage wikiArticlePage;

    @BeforeClass
    public void initPages() {
        wikiMainPage = new WikiMainPage(driver, wait);
    }

    @Test(priority = 1)
    public void testHomepageLoads() {
        wikiMainPage.load(BASE_URL);
        Assert.assertTrue(wikiMainPage.isPageLoaded());
    }

    @Test(priority = 3)
    public void testSearchButtonIsDisplayed() {
        Assert.assertTrue(wikiMainPage.isSearchButtonDisplayed());
    }

    @Test(priority = 4)
    public void testLanguagesListNotEmpty() {
        Assert.assertFalse(wikiMainPage.getLanguageLinks().isEmpty());
    }

    @Test(priority = 5)
    public void testSearchForSelenium() {
        wikiArticlePage = wikiMainPage.searchFor(SEARCH_TEXT);
        Assert.assertTrue(wikiArticlePage.isOpenedFor(SEARCH_TEXT));
    }

    @Test(priority = 6)
    public void testSeleniumPageTitle() {
        Assert.assertTrue(wikiArticlePage.getHeadingText().startsWith(SEARCH_TEXT));
    }

    @Test(priority = 7)
    public void testContentAreaVisible() {
        Assert.assertTrue(wikiArticlePage.isContentDisplayed());
    }

    @Test(priority = 8)
    public void testFirstParagraphNotEmpty() {
        Assert.assertFalse(wikiArticlePage.getFirstParagraphText().isEmpty());
    }

    @Test(priority = 9)
    public void testReturnToHomePage() {
        wikiMainPage.load(BASE_URL);
        Assert.assertTrue(wikiMainPage.isPageLoaded());
    }

    @Test(priority = 10)
    public void testBirthdayModeToggle() {
        wikiMainPage.toggleBirthdayMode();
        Assert.assertTrue(wikiMainPage.isBirthdayModeEnabled());
    }

    @Test(priority = 11)
    public void testSeleniumUrlContainsArticleName() {
        wikiArticlePage = wikiMainPage.searchFor(SEARCH_TEXT);
        Assert.assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains(SEARCH_TEXT));
    }
}
