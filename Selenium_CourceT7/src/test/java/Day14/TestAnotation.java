package Day14;

import Day15.WorkAssert;
import io.qameta.allure.*;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Issue;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.Story;
import io.qameta.allure.TmsLink;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import static io.qameta.allure.SeverityLevel.CRITICAL;

public class TestAnotation {
    WebDriver driver;
    /**
     * @BeforeTest 2
     * @AfterTest
     * @BeforeSuite 1
     * @AfterSuite
     * @BeforeClass 3
     * @AfterClass
     * @BeforeMethod 5
     * @AfterMethod
     * @Test 5
     */

    @BeforeMethod
    public void beforeMethod() {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
    }

    @Test (priority = 0)
    @Description("This test attempts to log into the website using a login and a password. Fails if any error happens.\n\nNote that this test does not test 2-Factor Authentication.")
    @Severity(CRITICAL)
    @Owner("John Doe")
    @Link(name = "Website", url = "https://dev.example.com/")
    @Story("AUTH-123")
    @TmsLink("TMS-456")
    public void example() {
        System.out.println("test case dau tien");
        Assert.assertTrue(true);
//        do action
    }
    @Test(priority = 1)
    @Epic("Web interface")
    @Feature("Essential features")
    @Story("AUTH-123")
    public void abc(){
        WorkAssert workAssert = new WorkAssert();
        System.out.println("test case cho abc");
        Assert.assertTrue(true);
        workAssert.getMessage();
    }
//    @BeforeSuite
//    public void beforeSuite() {
//        System.out.println(" before suite");
//    }

    @AfterMethod
    public void afterMethod() {
//        driver.quit();
    }

//    @BeforeTest
//    public void beforetest() {
//        System.out.println("before test");
//    }
//    @BeforeClass
//    public void beforeClass() {
//        System.out.println("before class");
//    }
}
