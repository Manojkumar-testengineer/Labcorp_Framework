package org.example.pages;

import org.example.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {
    protected WebDriver driver;
    protected WaitUtils waitUtils;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }
    public void clickElement(By locator) {
        waitUtils.waitForElementToBeClickable(locator, 20).click();
    }

    public void enterText(By locator, String text) {
        WebElement element = waitUtils.waitForElementToBeVisible(locator, 20);
        element.clear();
        element.sendKeys(text);
    }
    public String getText(By locator) {
        return waitUtils.waitForElementToBeVisible(locator, 20).getText();
    }

    public boolean isElementDisplayed(By locator) {
        try {
            return waitUtils.waitForElementToBeVisible(locator, 10).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public WebElement fluentWaitElement(By locator) {
        return waitUtils.fluentWaitForElement(locator, 20, 500);
    }
    public void setImplicitWait(int timeout) {
        waitUtils.setImplicitWait(timeout);
    }
}


