package steps;

import PageObjectLayout.LoginPageLayout;
import hooks.Hooks;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import org.openqa.selenium.WebDriver;

public class LoginStep {
    WebDriver driver;
    LoginPageLayout loginPageLayout;

    public LoginStep(Hooks hooks) {
        // lấy driver từ BaseTest
        this.driver = hooks.getWebDriver();
        this.loginPageLayout = new LoginPageLayout(driver);
    }
    @Then("Login page should be displayed")
    public void loginPageShouldBeDisplayed() {
        System.out.println("Login page is displayed");
    }

    @When("User enters user name {string}")
    public void userEntersUserName(String userName) {
        System.out.println("Enter username");
        loginPageLayout.enterUserName(userName);
    }

    @And("^User enters password \"([^\"]*)\"$")
    public void userEntersPassword(String password) {
        System.out.println("Enter password");
        loginPageLayout.enterPassword(password);
    }

    @And("User hits on submit button")
    public void userHitsSubmitButton() {
        System.out.println("Click submit");
        loginPageLayout.submit();
    }

    @Then("User login successfully")
    public void userLoginSuccessfully() {
        System.out.println("Login successful");
    }

    @When("User enters invalid user name")
    public void userEntersInvalidUserName() {
        System.out.println("Enter invalid username");
    }

    @When("User enters invalid password")
    public void userEntersInvalidPassword() {
        System.out.println("Enter invalid password");
    }

    @When("User hits submit button")
    public void userHitsSubmitButtonInvalid() {
        System.out.println("Click submit with invalid data");
    }

    @Then("A warning message should be display")
    public void warningMessageShouldBeDisplayed() {
        System.out.println("Warning message displayed");
    }

}