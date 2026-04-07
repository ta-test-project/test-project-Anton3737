package com.softserve.academy.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(BaseTest.class);

    protected static WebDriver driver;

    @BeforeAll
    static void setUp() {
        logger.info("setUp method is started his work ");

        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("intl.accept_languages", "en-GB, en");
//        ChromeOptions options = new ChromeOptions();
        options.addArguments("--lang=en");
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");

        driver = WebDriverManager.firefoxdriver().capabilities(options).create();
//        driver = WebDriverManager.chromedriver().capabilities(options).create();
        driver.manage().window().maximize();

        logger.info("WebDriver initialized successfully");
    }


    @AfterEach
    void cleanUp() {
        logger.info("cleanUp method is started his work  after each test");

        if (driver != null) {
            driver.navigate().refresh();
            driver.manage().deleteAllCookies();
        }
        logger.info("cleanUp method was worked out successfully after each test");
    }

    @AfterAll
    static void tearDown() {
        logger.info("tearDown method is started his work  after each test");

        if (driver != null) {
            driver.quit();
        }
        logger.info("tearDown method was worked out successfully after each test");
    }
}
