package hooks;

import common.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import io.cucumber.java.Scenario;
import utils.AllureUtils;

public class Hooks extends BaseTest {
    @Before
    public void setUp() {
        System.out.println("Browser opened before scenario");
        driver = getBrowserDriver("chrome", "https://demo.guru99.com/V1/index.php");
    }

    @After
    public void tearDown(Scenario scenario) {
        final byte[] screenshot = AllureUtils.takeScreenshot(driver);
        scenario.attach(screenshot, "image/png", "Screenshot");
            closeBrowser();
        }
    }
