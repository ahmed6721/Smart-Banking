package com.runnerfile;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "./src/main/resources/Cucumber/Login1.feature", // Path to your feature files
glue = "com.cucumber.bdd.login", // Path to your step definition package
plugin = { "json:target/cucumbr.json" }, // Reporting plugins
monochrome = true // Readable console output
)
public class runner extends AbstractTestNGCucumberTests {
	


}

