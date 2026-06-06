package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.example.utils.SeleniumUtils;

import java.util.List;
import java.util.Set;

public class JobDetailsPage {

    private WebDriver driver;
    private SeleniumUtils utils;

    private static final By JOB_TITLE = By.xpath("//h1[contains(@class, 'job-title')]");
    private static final By JOB_LOCATION = By.xpath("//div[@data-ph-at-id='job-info']//span[contains(@class, 'job-location')]");
    private static final By JOB_ID = By.xpath("//div[@data-ph-at-id='job-info']//span[contains(@class, 'jobId')]");
    private static final By APPLY_BUTTON = By.xpath("//a[contains(@aria-label, 'Apply Now')]");

    private String storedJobTitle;
    private String storedJobLocation;
    private String storedJobId;

    public JobDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.utils = new SeleniumUtils(driver);
    }

    public String getJobTitle() {
        try {
            String title = utils.getText(JOB_TITLE);
            storedJobTitle = title;
            return title;
        } catch (Exception e) {
            return null;
        }
    }

    public String getJobLocation() {
        try {
            String location = utils.getText(JOB_LOCATION);
            storedJobLocation = location;
            return location;
        } catch (Exception e) {
            return null;
        }
    }

    public String getJobId() {
        try {
            String jobId = utils.getText(JOB_ID);
            storedJobId = jobId;
            return jobId;
        } catch (Exception e) {
            return null;
        }
    }

    public String getJobResponsibilitiesFirstPoint() {
        return driver.findElement(By.xpath("//p[contains(text(), 'crystal reports')]")).getText();
    }

    public String getJobResponsibilitiesSecondPoint() {
        return driver.findElement(By.xpath("//p[contains(text(), 'associated documents')]")).getText();
    }

    public String getJobResponsibilitiesThirdPoint() {
        return driver.findElement(By.xpath("//p[contains(text(), 'Improvement efforts')]")).getText();
    }

    public boolean verifyTextInPage(String text) {
        try {
            By textLocator = By.xpath("//*[contains(text(), '" + text + "')]");
            return utils.isElementPresent(textLocator);
        } catch (Exception e) {
            return false;
        }
    }

    public void clickApplyButton() {
        utils.click(APPLY_BUTTON);
        utils.waitForPageLoad();
        switchWindow();
    }

    public void switchWindow() {
        String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    public String getStoredJobTitle() {
        return storedJobTitle;
    }

    public String getStoredJobLocation() {
        return storedJobLocation;
    }

    public String getStoredJobId() {
        return storedJobId;
    }
}

