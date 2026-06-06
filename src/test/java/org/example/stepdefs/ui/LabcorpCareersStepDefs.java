package org.example.stepdefs.ui;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.junit.Assert;
import org.example.config.FrameworkConfig;
import org.example.pages.*;
import org.example.utils.DriverManager;

public class LabcorpCareersStepDefs {

    private WebDriver driver;
    private LabcorpHomePage homePage;
    private CareersPage careersPage;
    private JobDetailsPage jobDetailsPage;
    private ApplicationPage applicationPage;

    private String searchedPosition;
    private String jobTitle;
    private String jobLocation;
    private String jobId;

    public LabcorpCareersStepDefs() {
        driver = DriverManager.getDriver();
    }

    @Given("User opens browser and navigates to Labcorp website")
    public void userOpensAndNavigatesToLabcorp() {
        homePage = new LabcorpHomePage(driver);
        homePage.navigateToHomePage(FrameworkConfig.LABCORP_BASE_URL);
        Assert.assertTrue("Labcorp website did not load", driver.getTitle().toLowerCase().contains("labcorp"));
    }

    @When("User clicks on Careers link")
    public void userClicksCareersLink() {
        Assert.assertTrue("Careers link is not visible", homePage.isCareersLinkVisible());
        homePage.clickCareersLink();
    }

    @And("User searches for {string} position")
    public void userSearchesForPosition(String positionName) {
        searchedPosition = positionName;
        careersPage = new CareersPage(driver);
        careersPage.searchForPosition(positionName);
    }

    @And("User clicks on the job position from search results")
    public void userClicksJobPosition() {
        careersPage.clickJobPosition(searchedPosition);
    }

    @Then("User verifies the Job Title is displayed")
    public void userVerifiesJobTitle() {
        jobDetailsPage = new JobDetailsPage(driver);
        jobTitle = jobDetailsPage.getJobTitle();
        Assert.assertNotNull("Job Title is not displayed", jobTitle);
        Assert.assertFalse("Job Title is empty", jobTitle.isEmpty());
    }

    @And("User verifies the Job Location is displayed")
    public void userVerifiesJobLocation() {
        jobLocation = jobDetailsPage.getJobLocation();
        Assert.assertNotNull("Job Location is not displayed", jobLocation);
        Assert.assertFalse("Job Location is empty", jobLocation.isEmpty());
    }

    @And("User verifies the Job ID is displayed")
    public void userVerifiesJobId() {
        jobId = jobDetailsPage.getJobId();
        Assert.assertNotNull("Job ID is not displayed", jobId);
        Assert.assertFalse("Job ID is empty", jobId.isEmpty());
    }

    @And("User verifies the first point of Job Responsibilities {string}")
    public void userVerifiesThirdParagraph(String expectedText) {
        String firstPoint = jobDetailsPage.getJobResponsibilitiesFirstPoint();
        Assert.assertEquals("First Point of Job Responsibilities is matched", expectedText, firstPoint);
    }

    @And("User verifies the second point of Job Responsibilities {string}")
    public void userVerifiesSecondBulletPoint(String expectedText) {
        String secondPoint = jobDetailsPage.getJobResponsibilitiesSecondPoint();
        Assert.assertEquals("Second Point of Job Responsibilities is matched", expectedText, secondPoint);
    }

    @And("User verifies the third point of Job Responsibilities {string}")
    public void userVerifiesThirdRequirement(String expectedText) {
        String thirdPoint = jobDetailsPage.getJobResponsibilitiesThirdPoint();
        Assert.assertEquals("Third Point of Job Responsibilities is matched", expectedText, thirdPoint);
    }

    @And("User clicks Apply Now button")
    public void userClicksApplyButton() {
        jobDetailsPage.clickApplyButton();
    }

    @And("User verifies Job Title matches on Application page")
    public void userVerifiesJobTitleOnApplicationPage() {
        applicationPage = new ApplicationPage(driver);
        String titleOnAppPage = applicationPage.getJobTitleOnApplicationPage();
        Assert.assertEquals("Job Title is matched", jobTitle, titleOnAppPage);
    }

    @And("User verifies Job Location matches on Application page")
    public void userVerifiesJobLocationOnApplicationPage() {
        String locationOnAppPage = applicationPage.getJobLocationOnApplicationPage();
        Assert.assertEquals("Job Location is matched", jobLocation.split("\n")[1].split(",")[0], locationOnAppPage.split(" ")[0]);
    }

    @And("User verifies Job ID matches on Application page")
    public void userVerifiesJobIdOnApplicationPage() {
        String jobIdOnAppPage = applicationPage.getJobIdOnApplicationPage();
        Assert.assertEquals("Job Id is matched", jobId.split(":")[1].trim(), jobIdOnAppPage);
    }

    @When("User clicks Return to Job Search button")
    public void userClicksReturnButton() {
        applicationPage.navigateBackToHome();
    }

    @Then("User is redirected back to Job Search page")
    public void userIsRedirectedBackToJobSearch() {
        Assert.assertNotNull("Job search page is not loaded", driver.getTitle());
    }
}