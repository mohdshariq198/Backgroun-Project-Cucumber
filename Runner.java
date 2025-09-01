package TestRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features="C:\\Users\\mohd.shariq\\IdeaProjects\\Background\\Feature2\\Background.feature",glue= {"StepDefinitions"},
        monochrome=true)

public class Runner {
}
