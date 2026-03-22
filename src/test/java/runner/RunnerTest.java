package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepDefinitions", "hook"},
        plugin = {"pretty","html:target/cucumber/cucumber.html",
                            "json:target/cucumber/cucumber.json"},
        monochrome = false,
        dryRun = false
)
public class RunnerTest {
}
