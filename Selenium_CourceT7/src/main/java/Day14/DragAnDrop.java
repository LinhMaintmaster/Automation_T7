package Day14;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DragAnDrop {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/test/drag_drop.html");
        WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(7));
        Actions actions = new Actions(driver);
//        WebElement DEBIT = myWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("bank")));
//        WebElement credit = myWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("shoppingCart4")));
//        WebElement source = myWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("credit2")));
//
//        actions.dragAndDrop(source, DEBIT).perform();

        WebElement sourceElem = myWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("credit1")));
        WebElement targetElem = myWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loan")));

        actions.clickAndHold(sourceElem).moveToElement(targetElem).release().build().perform();
    }
}
