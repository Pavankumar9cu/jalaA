package runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "@target/rerun.txt",   // <-- rerun only failed scenarios
    glue = {"stepdefs","hooks"},
    plugin = {
        "pretty",
        "html:target/rerun-report.html"
    },
    monochrome = true
)
public class RerunTestRunner { }