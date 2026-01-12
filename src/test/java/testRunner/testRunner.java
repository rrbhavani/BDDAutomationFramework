package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

@CucumberOptions(
        features = "/src/test/resources/login.feature", // Correct path to the feature file
        glue = "/src/test/java/stepdefinitions/LoginSteps", // Path to step definitions
        plugin = {"pretty", "html:target/cucumber-reports"} // Generate HTML report
)
public class testRunner extends AbstractTestNGCucumberTests {


    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Before execution of suite");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("After execution of suite");
    }

    @BeforeClass
    public void beforeClass(ITestContext context) {
        System.out.println("Before Class");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("After Class");
    }

}