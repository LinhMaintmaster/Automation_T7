package Day14;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MouseAction {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
        WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(7));
        Actions actions = new Actions(driver);
        WebElement rightClickMe = myWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='right click me']")));
//            actions.contextClick(rightClickMe).perform();
        WebElement doubleClickMe = myWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Double-Click Me To See Alert']")));
        actions.doubleClick(doubleClickMe).perform();
        Thread.sleep(5000);
        Alert alert = driver.switchTo().alert();
        alert.accept();
        Thread.sleep(5000);
        driver.quit();
    }
}
