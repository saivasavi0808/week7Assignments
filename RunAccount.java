package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;
//annotate cucumber options
@CucumberOptions(features="src/test/java/Account",
glue={"steps","hooksImplementation"},
publish=true)

public class RunAccount extends AbstractTestNGCucumberTests {

}
