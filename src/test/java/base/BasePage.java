package base;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.ConfigReader;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected JavascriptExecutor js;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getTimeout()));
        this.js = (JavascriptExecutor) driver;
    }

    protected WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void scrollToElement(By locator) {
        WebElement element = waitForElement(locator);
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    protected void click(By locator) {
        try {
            scrollToElement(locator);
            waitForClickable(locator).click();
        } catch (ElementClickInterceptedException e) {
            WebElement element = waitForElement(locator);
            js.executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            throw new RuntimeException("Unable to click element: " + locator + " | " + e.getMessage());
        }
    }

    protected void type(By locator, String value) {
        try {
            WebElement element = waitForElement(locator);
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
            element.clear();
            element.sendKeys(value);
        } catch (Exception e) {
            throw new RuntimeException("Unable to type in element: " + locator + " | " + e.getMessage());
        }
    }

    protected String getText(By locator) {
        try {
            return waitForElement(locator).getText();
        } catch (Exception e) {
            throw new RuntimeException("Unable to get text: " + locator + " | " + e.getMessage());
        }
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitForElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}