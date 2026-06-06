package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.example.utils.SeleniumUtils;

public class LabcorpHomePage extends BasePage {
    
    private WebDriver driver;
    private SeleniumUtils utils;

    private static final By CAREERS_LINK = By.xpath("//a[contains(@target, 'self') and contains(text(), 'Careers')]");
    
    public LabcorpHomePage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.utils = new SeleniumUtils(driver);
    }
    
    public void navigateToHomePage(String url) {
        utils.navigateTo(url);
        acceptCookies();
        utils.waitForPageLoad();
    }
    
    public void clickCareersLink() {
        try {
            utils.click(CAREERS_LINK);
        } catch (Exception e) {
            System.out.println("Careers link not clicked");
        }
        utils.waitForPageLoad();
    }
    
    public boolean isCareersLinkVisible() {
        return utils.isElementDisplayed(CAREERS_LINK);
    }

    public void acceptCookies() {
        try {
            By accept = By.id("onetrust-accept-btn-handler");
            waitUtils.waitForElementToBeClickable(accept, 10);
            clickElement(accept);
            System.out.println("✓ Cookies accepted (id)");
        } catch (Exception e) {
            System.out.println("Cookie popup not displayed");
        }
    }
}

