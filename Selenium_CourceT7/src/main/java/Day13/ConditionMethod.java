package Day13;

import org.example.A;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.Set;

public class ConditionMethod {
    public static void acb(){
        System.out.println("hjgdf");
    }
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(4000);
        WebElement userName = driver.findElement(By.name("username")); //=> trả veef lỗi là no such element => unlocate elem
        WebElement password = driver.findElement(By.name("password"));

        //trả veef một list,
        // trả [] , get của list = 0
        List<WebElement> listElm = driver.findElements(By.name("abc"));


        if(userName.isDisplayed() && password.isDisplayed()){
            System.out.println("all displayed");
        } else {
            System.out.println("missing");
        }
        boolean flag = userName.isEnabled();
        if(flag) {
            System.out.println("enabled");
        }


        AAA objectA = new AAA();
        AAA objectA1 = new AAA("bien a");
        AAA objectA2 = new AAA("bien a", 3543);

        driver.quit();
    }
}
