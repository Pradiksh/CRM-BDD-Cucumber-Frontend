package MyRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "C:/Users/Pradiksh Soman/IdeaProjects/CRMBDDCucumber/src/main/java/Feature/DealsWithMap.feature",
        glue = "StepDefenitions",
        plugin = {"pretty","html:target/cucumber-reports.html","json:target/cucumber.json"},
        dryRun=false,
        monochrome = true
)

public class Runner {
}
