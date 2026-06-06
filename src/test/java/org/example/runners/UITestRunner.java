package org.example.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/ui",
        glue = {"org.example.stepdefs.ui", "org.example.hooks"},
        plugin = {
                "pretty",
                "html:target/reports/ui-test-report.html",
                "json:target/reports/ui-test-report.json",
                "junit:target/reports/ui-test-report.xml"
        },
        monochrome = true,
        tags = ""
)
public class UITestRunner {
}