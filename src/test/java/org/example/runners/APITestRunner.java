package org.example.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/api",
        glue = {"org.example.stepdefs.api"},
        plugin = {
                "pretty",
                "html:target/reports/api-test-report.html",
                "json:target/reports/api-test-report.json",
                "junit:target/reports/api-test-report.xml"
        },
        monochrome = true,
        tags = "@API"
)
public class APITestRunner {
}

