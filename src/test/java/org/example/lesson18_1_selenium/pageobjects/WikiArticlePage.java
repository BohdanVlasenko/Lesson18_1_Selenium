package org.example.lesson18_1_selenium.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WikiArticlePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(id = "firstHeading")
    private WebElement heading;

    @FindBy(css = "#mw-content-text .mw-parser-output > p")
    private WebElement firstParagraph;

    @FindBy(id = "mw-content-text")
    private WebElement contentArea;

    public WikiArticlePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public String getHeadingText() {
        return heading.getText().trim();
    }

    public boolean isContentDisplayed() {
        return contentArea.isDisplayed();
    }

    public String getFirstParagraphText() {
        return firstParagraph.getText();
    }

    public boolean isOpenedFor(String articleTitle) {
        wait.until(ExpectedConditions.urlContains(articleTitle));
        return true;
    }
}
