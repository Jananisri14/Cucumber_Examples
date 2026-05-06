package Runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    plugin = {"pretty"},
    features = "src\\test\\resources\\seleniumdemo\\login.feature",
    glue = "withcucumberdemo",
    tags = "@ValidCredentials"
)
public class Junitrunnerdemo {
}