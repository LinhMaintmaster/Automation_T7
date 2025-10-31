package Day15;

import Day16.TestListener;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.ExcelUtils;

import java.io.IOException;
import java.time.Duration;

@Listeners(TestListener.class)
public class WorkAssert {
    WebDriver driver;
    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }
    @Test(dataProvider = "loginUnHappyCaseData")
    public  void unHappyLoginCase(String userName, String password, String errorMessage) {
        System.out.println(userName);
        System.out.println(userName);
        driver.findElement(By.id("username")).sendKeys(userName);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("submit")).click();
        String actualErrorMessage =  driver.findElement(By.id("error")).getText();
        Assert.assertEquals(actualErrorMessage, errorMessage, "Message does not match");
    }

    @DataProvider(name= "loginUnHappyCaseData")
    public Object[][] getLoginData() throws IOException {
        String filePath = System.getProperty("user.dir") +  "/testData/loginData.xlsx";
        ExcelUtils.loadFile(filePath, "login");
        int rowCount = ExcelUtils.readRowCount();

//       đọc số lượng cột trong dòng dữ liệu, ( tính từ dòng từ dòng 2)
        int columnCount = ExcelUtils.readColumnCount(1);

        Object[][] data = new Object[rowCount - 1][columnCount];
        for (int i = 1; i<rowCount; i++) {
            for(int j=0; j<columnCount; j++) {
                data[i-1][j] = ExcelUtils.readCellData(i, j);
            }
        }
        ExcelUtils.closeFile();
        return data;
    }


    @Step("Get Alert message for un happy case")
    public void getMessage() {
        System.out.println("Get message");
    }
}

