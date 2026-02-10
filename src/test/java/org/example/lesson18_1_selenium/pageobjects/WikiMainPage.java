package org.example.lesson18_1_selenium.pageobjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class WikiMainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(id = "searchInput")
    private WebElement searchInput;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    @FindBy(css = "a.link-box")
    private List<WebElement> languageLinks;

    @FindBy(css = ".cdx-toggle-switch")
    private WebElement birthdayModeToggle;

    @FindBy(id = "wikipedia25-cta-button")
    private WebElement birthdayCtaButton;

    public WikiMainPage(WebDriver driver, WebDriverWait wait) {

        this.driver = driver;
        this.wait = wait;

        PageFactory.initElements(driver, this);
    }

    public void load(String url) {
        driver.get(url);
    }

    public boolean isPageLoaded() {
        wait.until(ExpectedConditions.visibilityOf(searchInput));
        return true;
    }

    public boolean isSearchButtonDisplayed() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton));
        return true;
    }

    public List<WebElement> getLanguageLinks() {
        return languageLinks;
    }

    public void toggleBirthdayMode() {
        birthdayModeToggle.click();
    }

    public boolean isBirthdayModeEnabled() {
        wait.until(ExpectedConditions.visibilityOf(birthdayCtaButton));
        return birthdayCtaButton.isDisplayed();
    }

    public WikiArticlePage searchFor(String text) {

        searchInput.clear();
        searchInput.sendKeys(text);
        searchInput.submit();

        return new WikiArticlePage(driver, wait);
    }

}
