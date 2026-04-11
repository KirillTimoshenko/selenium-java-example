package pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected void click(By locator) { wait.until(ExpectedConditions.elementToBeClickable(locator)).click(); }
    protected void clickWithJsFallback(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        try {
            element.click();
        } catch (WebDriverException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }
    protected void jsClick(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }
    protected void clickAndWait(By locator, ExpectedCondition<?> condition) {
        clickWithJsFallback(locator);
        try {
            wait.until(condition);
        } catch (TimeoutException firstFailure) {
            jsClick(locator);
            wait.until(condition);
        }
    }
    protected void type(By locator, String value) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", el);
        el.click();
        el.clear();
        el.sendKeys(value);
        if (!value.equals(el.getAttribute("value"))) {
            ((JavascriptExecutor) driver).executeScript(
                    """
                    const element = arguments[0];
                    const nextValue = arguments[1];
                    const prototype = element.tagName === 'TEXTAREA'
                            ? window.HTMLTextAreaElement.prototype
                            : window.HTMLInputElement.prototype;
                    const valueSetter = Object.getOwnPropertyDescriptor(prototype, 'value').set;
                    valueSetter.call(element, nextValue);
                    element.dispatchEvent(new Event('input', { bubbles: true }));
                    element.dispatchEvent(new Event('change', { bubbles: true }));
                    """,
                    el,
                    value
            );
        }
    }
    protected void waitForValue(By locator, String value) {
        wait.until(ExpectedConditions.attributeToBe(locator, "value", value));
    }
    protected String text(By locator) { return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText(); }
    protected boolean isPresent(By locator) { return !driver.findElements(locator).isEmpty(); }
    protected boolean waitForAbsent(By locator) {
        try {
            wait.until(ExpectedConditions.numberOfElementsToBe(locator, 0));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
