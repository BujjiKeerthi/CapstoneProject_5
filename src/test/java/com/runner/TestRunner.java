package com.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resource/wordpress.feature",
		glue="com.stepdefination",
		plugin = {
				"pretty",
				"html:target/cucumber-report.html"
				
		},
		monochrome = true
		
	
		)
public class TestRunner extends AbstractTestNGCucumberTests {

}
