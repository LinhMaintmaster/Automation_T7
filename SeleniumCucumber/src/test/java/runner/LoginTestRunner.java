package runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"steps", "hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",   // HTML
                "json:target/cucumber-reports/cucumber.json",   // JSON
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" // Allure
        },
        tags = "@smoke"
)
public class LoginTestRunner extends AbstractTestNGCucumberTests {
}
