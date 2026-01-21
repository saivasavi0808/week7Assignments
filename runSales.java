package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
//annotate cucumberoptions
@CucumberOptions(features="src/test/java/Feature",
glue="stepdef",
publish=true)
//extending AbstractTestNGCucumberTests
public class runSales extends AbstractTestNGCucumberTests {

}
