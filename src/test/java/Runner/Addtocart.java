package Runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(plugin= {"pretty","html:target/cucumber-reports/Cucumber2.html"},
features="src\\test\\resources\\seleniumdemo\\cart.feature",
glue="withcucumberdemo")

public class Addtocart extends AbstractTestNGCucumberTests {
  
 }

