package GuruBank.common;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    WebDriver driver;
    private long longTimeOut = 5;

    /**
     * Get By Locator
     * @param locatorType
     * @return
     */
    public By getByLocator(String locatorType) {
        String locatorLower = locatorType.trim().toLowerCase();
        By by = null;
        if (locatorLower.startsWith("id=")) {
            by = By.id(locatorType.substring(3).trim());
        } else if (locatorLower.startsWith("name=")) {
            by = By.name(locatorType.substring(5).trim());
        } else if (locatorLower.startsWith("class=")) {
            by = By.className(locatorType.substring(6).trim());
        } else if (locatorLower.startsWith("css=")) {
            by = By.cssSelector(locatorType.substring(4).trim());
        } else if (locatorLower.startsWith("xpath=")) {
            by = By.xpath(locatorType.substring(6).trim());
        } else {
            throw new RuntimeException("Unsupported locator type: " + locatorType);
        }

        return by;
    }


    public By getByLocator(String locatorType, String... dynamicValues) {
        locatorType = locatorType.trim();
        if (locatorType.contains("%s") && dynamicValues.length > 0) {
            locatorType = String.format(locatorType, (Object[]) dynamicValues);
        }
        String lower = locatorType.toLowerCase();
        By by;
        if (lower.startsWith("id=")) {
            by = By.id(locatorType.substring(3).trim());
        } else if (lower.startsWith("name=")) {
            by = By.name(locatorType.substring(5).trim());
        } else if (lower.startsWith("class=")) {
            by = By.className(locatorType.substring(6).trim());
        } else if (lower.startsWith("css=")) {
            by = By.cssSelector(locatorType.substring(4).trim());
        } else if (lower.startsWith("xpath=")) {
            by = By.xpath(locatorType.substring(6).trim());
        } else {
            throw new RuntimeException("Unsupported locator type: " + locatorType);
        }

        return by;
    }


    /**
     * Get Dymanic locator
     * @param locatoryType
     * @param dynamicvalues
     * @return
     */
    public static String getDynamicLocator( String locatoryType,  String... dynamicvalues) {
        String locator = locatoryType.trim();
        if(locator.contains("%s") && dynamicvalues.length > 0) {
            locator = String.format(locator, (Object[]) dynamicvalues);
        }
        return locator;
    }

    /**
     * Get web element
     * @param driver
     * @param locatorType
     * @return
     */
    public WebElement getWebElement(WebDriver driver, String locatorType) {
        return driver.findElement(getByLocator(locatorType));
    }

    /**
     * Get web element with dynamic value
     * @param driver
     * @param locatorType
     * @param dynamicValues
     * @return
     */
    public WebElement getWebElement(WebDriver driver, String locatorType, String... dynamicValues) {
        return driver.findElement(getByLocator(getDynamicLocator(locatorType, dynamicValues)));
    }

    /**
     * wait for element visibile - timeout - 5s
     * @param driver
     * @param locator
     */
    public void waitForElementVisible(WebDriver driver, String locator) {
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(longTimeOut));
        explicitWait.until(ExpectedConditions.visibilityOfElementLocated(getByLocator(locator)));
    }

    public void waitForElementVisible(WebDriver driver, String locator, String... dynamicValues) {
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(longTimeOut));
        explicitWait.until(ExpectedConditions.visibilityOfElementLocated(getByLocator(getDynamicLocator(locator, dynamicValues))));
    }

    /**
     * wait for element in visibile - timeout - 5s
     *
     * @param driver
     * @param locator
     */
    public void waitForInElementVisible(WebDriver driver, String locator) {
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(longTimeOut));
        explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(getByLocator(locator)));
    }

    /**
     * Waits until the specified element is clickable on the page.
     *
     * @param driver instance of WebDriver
     * @param locator the locator string
     */
    public void waitForElementClickable(WebDriver driver, String locator) {
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(longTimeOut));
        explicitWait.until(ExpectedConditions.elementToBeClickable(getByLocator(locator)));
    }

    /**
     * Waits until the specified element is clickable on the page with dynamic value
     *
     * @param driver instance of WebDriver
     * @param locator the locator string
     * @param dynamicValues dynamic value
     */
    public void waitForElementClickable(WebDriver driver, String locator, String... dynamicValues) {
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(longTimeOut));
        explicitWait.until(ExpectedConditions.elementToBeClickable(getByLocator(locator, dynamicValues)));
    }

    /**
     * Waits until the element is selected.
     *
     * @param driver  WebDriver instance
     * @param locator locator string (e.g., "id=checkbox1", "xpath=//input[@type='checkbox']")
     */
    public void waitForElementSelected(WebDriver driver, String locator) {
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(longTimeOut));
        explicitWait.until(ExpectedConditions.elementToBeSelected(getByLocator(locator)));
    }

    /**
     * Checks if the element is enabled.
     *
     * @param driver  WebDriver instance
     * @param locator locator string
     * @return true if the element is enabled, otherwise false
     */
    public boolean isElementEnable(WebDriver driver, String locator) {
        waitForElementClickable(driver, locator);
        return  getWebElement(driver, locator).isEnabled();
    }

    /**
     * Checks if the dynamic element is enabled.
     *
     * @param driver         WebDriver instance
     * @param locator        locator string with dynamic placeholders
     * @param dynamicValues  values to replace in the locator
     * @return true if the element is enabled, otherwise false
     */
    public boolean isElementEnable(WebDriver driver, String locator, String... dynamicValues) {
        waitForElementClickable(driver, locator, dynamicValues);
        return getWebElement(driver, locator, dynamicValues).isEnabled();
    }

    /**
     * Gets an element's attribute value.
     *
     * @param driver    WebDriver instance
     * @param locator   locator string
     * @param attribute attribute name
     * @return the attribute value
     */
    public String getElementAtribute(WebDriver driver, String locator, String attribute) {
        waitForElementVisible(driver, locator);
        return getWebElement(driver, locator).getAttribute(attribute);
    }

    /**
     * Gets an attribute value from a dynamic element.
     *
     * @param driver         WebDriver instance
     * @param locator        locator string with dynamic placeholders
     * @param attribute      attribute name
     * @param dynamicValues  values to replace in the locator
     * @return the attribute value
     */
    public String getElementAtribute(WebDriver driver, String locator, String attribute, String... dynamicValues) {
        waitForElementVisible(driver, locator, dynamicValues);
        return getWebElement(driver, locator, dynamicValues).getAttribute(attribute);
    }

    /**
     * Gets the visible text of the element.
     *
     * @param driver  WebDriver instance
     * @param locator locator string
     * @return the element's text
     */
    public String getTextElement(WebDriver driver, String locator){
        waitForElementVisible(driver, locator);
        return getWebElement(driver, locator).getText();
    }

    /**
     * Gets the visible text of a dynamic element.
     *
     * @param driver         WebDriver instance
     * @param locator        locator string with dynamic placeholders
     * @param dynamicValues  values to replace in the locator
     * @return the element's text
     */
    public String getTextElement(WebDriver driver, String locator, String... dynamicValues){
        waitForElementVisible(driver, locator, dynamicValues);
        return getWebElement(driver, locator).getText();
    }

    /**
     * Sends text input to the element after clearing it.
     *
     * @param driver  WebDriver instance
     * @param locator locator string
     * @param value   text value to send
     */
    public void sendkeyToElement(WebDriver driver, String locator, String value) {
        waitForElementVisible(driver, locator);
        getWebElement(driver, locator).clear();
        getWebElement(driver, locator).sendKeys(value);
    }

    /**
     * Click to specific element
     * @param driver WebDriver instance
     * @param locator locator string
     */
    public void clickToElement(WebDriver driver, String locator){
        waitForElementClickable(driver, locator);
        getWebElement(driver, locator).click();
    }

    /**
     * Wait for alert visible
     * @param driver
     * @return
     */
    public Alert waitForAlertVisible(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(longTimeOut));
        return wait.until(ExpectedConditions.alertIsPresent());
    }

    public void acceptAlert(WebDriver driver) {
        waitForAlertVisible(driver).accept();
    }

    public String getTextAlert(WebDriver driver) {
        return waitForAlertVisible(driver).getText();
    }
    public void closeAlert(WebDriver driver) {
        waitForAlertVisible(driver).dismiss();
    }
//    viet ham visible voi dynamic value

//    hàm click, hàm sendkey
}
