package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/");
//        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
//        Locator Id
        System.out.println(driver.findElement(By.xpath("//*[contains(@class, 'oxd-input')]")).isDisplayed() + "  test");
//        driver.findElement(By.id("spc-login-register-flyout")).click();
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[contains(@class, 'orangehrm-login-button')]")).click();
        driver.close();
//        driver.findElement(By.linkText("BEAUTY")).click();
//        driver.findElement(By.partialLinkText("FASHION")).click();

//            Css with id

    }
}