package Day13;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleDatePicker {
//    public void setDate(String date, String month, String year) {
//
//    }
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/datepicker/");
        Thread.sleep(4000);
        WebElement datePickerFrame = driver.findElement(By.className("demo-frame"));
        driver.switchTo().frame(datePickerFrame);
        WebElement datePicker = driver.findElement(By.id("datepicker"));
        datePicker.click();
        Thread.sleep(2000);
        String exDate = "10";
        String month = "May";
        String year = "2025";
        int exyeear = 2025;
//        kiểm trả year lớn hơn hay nhỏ hơn current year, nế
        while (true) {
            String currentYear = driver.findElement(By.className("ui-datepicker-year")).getText();
            String currentMonth = driver.findElement(By.className("ui-datepicker-month")).getText();
            if(currentYear.equalsIgnoreCase(year) && currentMonth.equals(month)) {
                break;
            }
            driver.findElement(By.xpath("//span[text()='Next']")).click();
        }
        driver.findElement(By.xpath("//a[@data-date='" + exDate + "']")).click();
    }
}
