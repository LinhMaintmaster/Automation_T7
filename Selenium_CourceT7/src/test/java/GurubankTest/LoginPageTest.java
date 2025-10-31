package GurubankTest;

import GuruBank.PageObjectLayout.LoginPageLayout;
import GuruBank.common.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class LoginPageTest extends BaseTest {
    LoginPageLayout loginPageLayout;
    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    public  void setup(String browserName) {
        System.out.println("url " +  getEnv().url());
        System.out.println("api url " +  getEnv().api_url());
        driver = getBrowserDriver(browserName, getEnv().url());
        loginPageLayout = new LoginPageLayout(driver);
    }

    @Test(groups = {"smoke", "login"})
    public void verifyLoginSuccessfull() {
        loginPageLayout.login("abc", "abc");
        String alert =  loginPageLayout.getTextAlert(driver);
        Assert.assertEquals(alert, "User is not valid");
        loginPageLayout.acceptAlert(driver);

    }

    @Test(groups = {"regression", "login"})
    public void verifyMessageWhenLoginFailed() {
        loginPageLayout.login("abc", "123");
        System.out.println("unhappy case");
//        Get aller message and verify
    }
    @Test(groups = {"regression", "login"})
    public void verifyMessageWhenLoginFaile2d() {
        loginPageLayout.login("abc", "123");
        System.out.println("unhappy case");
//        Get aller message and verify
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        closeBrowser();
    }
}
