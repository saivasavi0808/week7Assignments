package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
//annotate cucumberoptions
@CucumberOptions(features="src/test/java/Feature",
glue="steps",
publish=true)

public class RunSalesDynamic extends AbstractTestNGCucumberTests {

}
