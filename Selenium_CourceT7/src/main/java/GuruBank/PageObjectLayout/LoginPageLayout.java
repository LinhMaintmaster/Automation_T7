package GuruBank.PageObjectLayout;

import GuruBank.pageObject.LoginPage;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;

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
    @Step("Login function")
    public void login(String userName, String password) {
        enterUserName(driver,userName);
        enterPassword(driver, password);
        submit(driver);
    }
}
