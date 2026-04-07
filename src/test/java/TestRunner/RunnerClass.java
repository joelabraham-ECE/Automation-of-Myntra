package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/Feature",
    glue = {"StepDefinition","Hooks"},
    plugin = {"pretty","html:target/report.html"},
    monochrome = true
)

public class RunnerClass extends AbstractTestNGCucumberTests {

}