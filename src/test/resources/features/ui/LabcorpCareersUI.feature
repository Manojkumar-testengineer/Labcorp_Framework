@UI
Feature: Labcorp Careers Job Search and Application

  Scenario: Search for QA Test Automation Developer position and verify job details
    Given User opens browser and navigates to Labcorp website
    When User clicks on Careers link
    And User searches for "QA Analyst" position
    And User clicks on the job position from search results
    Then User verifies the Job Title is displayed
    And User verifies the Job Location is displayed
    And User verifies the Job ID is displayed
    And User verifies the first point of Job Responsibilities "Provide monthly and quarterly quality metric reports for clients and leadership using databases and crystal reports"
    And User verifies the second point of Job Responsibilities "Assist staff with training in MasterControl, update and maintain all lab general and quality procedures, forms and associated documents"
    And User verifies the third point of Job Responsibilities "Provide data for quality teams and support all Quality Improvement efforts"
    And User clicks Apply Now button
    And User verifies Job Title matches on Application page
    And User verifies Job Location matches on Application page
    And User verifies Job ID matches on Application page
    When User clicks Return to Job Search button
    Then User is redirected back to Job Search page