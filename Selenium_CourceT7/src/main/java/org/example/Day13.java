package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day13 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(5000);
        String titlepage = driver.getTitle();
        String currentUrl = driver.getCurrentUrl();
        System.out.println("tilepage " + titlepage +  " current url " + currentUrl);
        System.out.println("windowhanle " + driver.getWindowHandle());
        driver.findElement(By.xpath("//a[@href='http://www.orangehrm.com']")).click();
        System.out.println("windowhanles " + driver.getWindowHandles());
        driver.quit();
    }
}
