package GuruBank.pageObject;

import GuruBank.common.BasePage;
import GuruBank.pageObjectUI.LoginPageUI;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    @Step("User enters user name")
    protected void enterUserName(WebDriver driver, String userName) {
        sendkeyToElement(driver, LoginPageUI.USER_NAME, userName);
    }
    @Step("User enters password")
    protected void enterPassword(WebDriver driver, String password) {
        sendkeyToElement(driver, LoginPageUI.PASSWORD, password);
    }
    @Step("User hits login button")
    protected void submit(WebDriver driver) {
        clickToElement(driver, LoginPageUI.SUBMIT_BUTTN);
    }

}
