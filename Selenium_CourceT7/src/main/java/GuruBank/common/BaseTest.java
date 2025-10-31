package GuruBank.common;

import GuruBank.utils.Properties;
import org.aeonbits.owner.ConfigFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class BaseTest {
    protected  WebDriver driver;

    /**
     * Open browser and access website
     * @param browserName : string
     * @param url : string
     * @return WebDriver
     */
    public WebDriver getBrowserDriver(String browserName, String url) {
        if(browserName.equalsIgnoreCase("chrome")){
            driver = new ChromeDriver();
        } else if(browserName.equalsIgnoreCase("firefox")){
            driver = new FirefoxDriver();
        } else if (browserName.equalsIgnoreCase("headless_chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("disable-gpu");
            driver = new ChromeDriver(options);
        }
        driver.manage().window().maximize();
        driver.get(url);
        return driver;
    }

    public WebDriver getWebDriver() {
        return this.driver;
    }

    protected void closeBrowser() {
        if(driver !=null) {
            driver.quit();
        }
    }
    public Properties.Environment urlEnvironment;

    public Properties.Environment getEnv() {
        String environment = System.getProperty("environment");
        if(environment == null || environment.isEmpty()){
            environment = "dev";
        }
        ConfigFactory.setProperty("env", environment);
        urlEnvironment = ConfigFactory.create(Properties.Environment.class);
        return  urlEnvironment;
    }
}
