package pageObject;


import common.BasePage;
import org.openqa.selenium.WebDriver;
import pageObjectUI.LoginPageUI;

public class LoginPage extends BasePage {

    protected void enterUserName(WebDriver driver, String userName) {
        sendkeyToElement(driver, LoginPageUI.USER_NAME, userName);
    }
    protected void enterPassword(WebDriver driver, String password) {
        sendkeyToElement(driver, LoginPageUI.PASSWORD, password);
    }

    protected void submit(WebDriver driver) {
        clickToElement(driver, LoginPageUI.SUBMIT_BUTTN);
    }

}
