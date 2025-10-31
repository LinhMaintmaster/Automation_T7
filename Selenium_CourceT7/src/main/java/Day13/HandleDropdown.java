package Day13;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandleDropdown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        Thread.sleep(4000);
        WebElement dropdown = driver.findElement(By.id("country"));
        Select select = new Select(dropdown);
//        select.selectByValue("japan");
//        select.selectByVisibleText("Canada");
        select.selectByIndex(3);
    }
}
