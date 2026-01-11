package Runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "./src/test/java/Featuress",
glue = {"StepDef","Hooks"}, monochrome = true, 
plugin = {"pretty", "html:target/cucumber-reports/report.html"},
tags = "@DemoTesting"
)
public class TestRunner extends AbstractTestNGCucumberTests{

	
}
