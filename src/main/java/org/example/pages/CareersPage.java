package org.example.pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.example.utils.SeleniumUtils;

public class CareersPage {

    private WebDriver driver;
    private SeleniumUtils utils;

    private static final By SEARCH_INPUT = By.xpath("//input[@id='typehead']");

    public CareersPage(WebDriver driver) {
        this.driver = driver;
        this.utils = new SeleniumUtils(driver);
    }

    public void searchForPosition(String positionName) {
        utils.waitForPageLoad();
        try {
            utils.sendKeys(SEARCH_INPUT, positionName);
            utils.unconditionalWait(2000);
            Assert.assertTrue("Position '" + positionName + "' is not visible in search results",
                    isPositionVisible(positionName));
        } catch (Exception e) {
            System.out.println("Search input not found or not interactable");
        }
        utils.waitForPageLoad();
    }

    public void clickJobPosition(String positionName) {
        By jobLink = By.xpath("//li//a[@data-ph-at-job-title-text='" + positionName + "']//div[contains(@class, 'job-title')]");
        utils.click(jobLink);
        utils.waitForPageLoad();
    }

    public boolean isPositionVisible(String positionName) {
        try {
            By jobPosition = By.xpath("//li//a[@data-ph-at-job-title-text='" + positionName + "']//div[contains(@class, 'job-title')]");
            return utils.isElementPresent(jobPosition);
        } catch (Exception e) {
            return false;
        }
    }
}