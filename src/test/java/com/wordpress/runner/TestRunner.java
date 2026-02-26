package com.wordpress.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "classpath:features",
        glue = "com.wordpress.steps",
        plugin = {"pretty"}        
)

public class TestRunner extends AbstractTestNGCucumberTests{
    
}