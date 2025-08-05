package Runnertest;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/features/Login.feature",
glue={"stepDefinitions","hooks"},
publish=true,
plugin= {"pretty","html:target/CucumberReport/Report1.html"}
)
public class MYRunner {

}
