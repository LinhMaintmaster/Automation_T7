package GuruBank.listnerManagement;

import GuruBank.common.BaseTest;
import GuruBank.utils.AllureUtils;
import org.openqa.selenium.WebDriver;
import org.testng.ITest;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static WebDriver driver;


    @Override
    public void onTestFailure(ITestResult result) {
        try {
            Object testClass = result.getInstance();
            WebDriver driver = ((BaseTest) testClass).getWebDriver();
            if (driver != null) {
                AllureUtils.takeScreenshot(driver);
            }
        } catch (Exception e) {
            e.printStackTrace(); // log error message
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        try {
            Object testClass = result.getInstance();
            WebDriver driver = ((BaseTest) testClass).getWebDriver();
            if (driver != null) {
                AllureUtils.takeScreenshot(driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
