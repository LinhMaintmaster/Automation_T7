package steps;

import hooks.Hooks;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class CommonStep {
    private WebDriver driver;

    public CommonStep(Hooks hooks) {
        this.driver = hooks.getWebDriver();
    }
    @When("User opens web site")
    public void openApp() {
        System.out.println("open app");
//        driver.get("https://demo.guru99.com/v4/");
    }
}
