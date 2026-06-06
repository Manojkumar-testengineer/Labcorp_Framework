package org.example.hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.example.utils.DriverManager;

public class Hooks {
    
    @Before("@UI")
    public void setUp() {
        // Initialize WebDriver before each scenario
        DriverManager.initializeDriver();
    }
    
    @After("@UI")
    public void tearDown() {
        // Close WebDriver after each scenario
        DriverManager.closeDriver();
    }
}