package GurubankTest;

import GuruBank.common.BaseTest;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class HomePageTest extends BaseTest {
    WebDriver driver;
    @Parameters({"browser"})
    @BeforeMethod
    public void setup(String browser) {
        driver = getBrowserDriver(browser, "https://demo.guru99.com/");
    }

    @Test
    public void testcase() {
        System.out.println("test");
    }

    @AfterMethod
    public void teardown() {
        closeBrowser();
    }
}
