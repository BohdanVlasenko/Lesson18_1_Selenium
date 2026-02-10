package org.example.lesson18_1_selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.time.Duration;

public abstract class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeClass
    @Parameters("browser")
    public void setupClass(@Optional("chrome") String browser) {

        switch (browser.toLowerCase()) {
            case "chrome" -> driver = WebDriverManager.chromedriver().create();
            case "firefox" -> driver = WebDriverManager.firefoxdriver().create();
            case "edge" -> driver = WebDriverManager.edgedriver().create();
            case "opera" -> driver = WebDriverManager.operadriver().create();
            case "safari" -> driver = WebDriverManager.safaridriver().create();
            case "ie" -> driver = WebDriverManager.iedriver().create();
            case "chromium" -> driver = WebDriverManager.chromiumdriver().create();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null)
            driver.quit();
    }
}
