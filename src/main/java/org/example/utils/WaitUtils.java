package org.example.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {
    private WebDriver driver;
    private WebDriverWait webDriverWait;
    private FluentWait<WebDriver> fluentWait;

    public WaitUtils(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement waitForElementToBeClickable(By locator, int timeout) {
        webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return webDriverWait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    public WebElement waitForElementToBeVisible(By locator, int timeout) {
        webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public WebElement waitForElementToBePresent(By locator, int timeout) {
        webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return webDriverWait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    public WebElement fluentWaitForElement(By locator, int timeout, int pollingInterval) {
        fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeout))
                .pollingEvery(Duration.ofMillis(pollingInterval))
                .ignoring(Exception.class);
        return fluentWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public void setImplicitWait(int timeout) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
    }
    public void waitForPageLoad(int timeout) {
        webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        webDriverWait.until(driver1 -> ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("return document.readyState").equals("complete"));
    }
}

