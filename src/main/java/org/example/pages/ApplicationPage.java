package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.example.utils.SeleniumUtils;

public class ApplicationPage {
    
    private WebDriver driver;
    private SeleniumUtils utils;

    private static final By AUTOFILL_WITH_RESUME = By.xpath("//a[contains(text(), 'Autofill with Resume')]");
    private static final By BACK_TO_JOB_POSTING = By.xpath("//span[contains(text(), 'Back to Job Posting')]");
    private static final By JOB_TITLE_FIELD = By.xpath("//h2");
    private static final By JOB_LOCATION_FIELD = By.xpath("//div[@data-automation-id='locations']//dd");
    private static final By JOB_ID_FIELD = By.xpath("//div[@data-automation-id='requisitionId']//dd");
    private static final By CAREERS_HOME = By.xpath("//button[text()='Careers Home']");

    public ApplicationPage(WebDriver driver) {
        this.driver = driver;
        this.utils = new SeleniumUtils(driver);
    }
    
    public String getJobTitleOnApplicationPage() {
        utils.click(AUTOFILL_WITH_RESUME);
        utils.click(BACK_TO_JOB_POSTING);
        try {
            return utils.getText(JOB_TITLE_FIELD);
        } catch (Exception e) {
            return null;
        }
    }
    
    public String getJobLocationOnApplicationPage() {
        try {
            return utils.getText(JOB_LOCATION_FIELD);
        } catch (Exception e) {
            return null;
        }
    }
    
    public String getJobIdOnApplicationPage() {
        try {
            return utils.getText(JOB_ID_FIELD);
        } catch (Exception e) {
            return null;
        }
    }

    public void navigateBackToHome() {
        utils.click(CAREERS_HOME);
        utils.waitForPageLoad();
    }
}

