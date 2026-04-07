package com.softserve.academy.services;

import com.softserve.academy.model.User;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class RegistrationService {

    private static final By SIGN_UP_BUTTON = By.cssSelector(".header_sign-up-btn > span");
    private static final By EMAIL_FIELD = By.id("email");
    private static final By FIRST_NAME_FIELD = By.id("firstName");
    private static final By PASSWORD_FIELD = By.id("password");
    private static final By REPEAT_PASSWORD_FIELD = By.id("repeatPassword");
    private static final By SUBMIT_BUTTON = By.cssSelector(".greenStyle");
    private static final By SUCCESS_MESSAGE = By.cssSelector(".mdc-snackbar__label");

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final Logger logger = LoggerFactory.getLogger(RegistrationService.class);


    public RegistrationService(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openRegistrationModal() {
        logger.info("Opening registration modal form");

        wait.until(ExpectedConditions.elementToBeClickable(SIGN_UP_BUTTON)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_FIELD));

        logger.debug("Registration modal form is opened successfully");

    }

    public void register(User user) {
        logger.info("Registration form was filled for user: {}", user.getEmail());

        enterText(EMAIL_FIELD, user.getEmail());
        enterText(FIRST_NAME_FIELD, user.getName());
        enterText(PASSWORD_FIELD, user.getPassword());
        enterText(REPEAT_PASSWORD_FIELD, user.getPassword());

        submit();

        logger.debug("Registration form was filled successfully for user: {}", user.getEmail());
    }

    private void enterText(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    private void submit() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(SUBMIT_BUTTON));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(SUCCESS_MESSAGE)).getText();
    }
}
