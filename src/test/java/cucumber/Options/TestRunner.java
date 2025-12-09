package cucumber.Options;

import org.junit.runner.RunWith;

//Below one are Deprecated and will use new version Junit5

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
//Deprecated in JUnit 5 we are using JUnit4 just for learning
@CucumberOptions(features= "src/test/java/features",plugin="json:target/jsonReport/cucumber-report.json",glue= {"stepDefinitions"})
public class TestRunner {

}

//@Suite
//public class TestRunner{
//	
//}

