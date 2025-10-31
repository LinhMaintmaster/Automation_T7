package PageObjectLayout;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import pageObject.LoginPage;
import pageObjectUI.LoginPageUI;

public class LoginPageLayout extends LoginPage {
    private WebDriver driver;

    public LoginPageLayout(WebDriver driver) {
        this.driver = driver;
    }
    /**
     * Login to system
     * @param userName : string
     * @param password : string
     */
//    @Step("Login function")
//    public void login(String userName, String password) {
//        enterUserName(driver,userName);
//        enterPassword(driver, password);
//        submit(driver);
//    }

    public void enterUserName(String userName) {
        sendkeyToElement(driver, LoginPageUI.USER_NAME, userName);
    }
    public void enterPassword(String password) {
        sendkeyToElement(driver, LoginPageUI.PASSWORD, password);
    }

    public void submit() {
        clickToElement(driver, LoginPageUI.SUBMIT_BUTTN);
    }
}
