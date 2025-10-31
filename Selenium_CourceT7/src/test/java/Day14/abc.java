package Day14;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class abc {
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
    public void example() {
        System.out.println("test case dau tien");
        Assert.assertTrue(false);
//        do action
    }
    @Test(priority = 1)
    public void abc(){
        System.out.println("test case cho abc");
        Assert.assertTrue(true);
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
