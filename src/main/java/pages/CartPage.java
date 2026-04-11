package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    private final By items = By.cssSelector(".cart_item");
    private final By title = By.cssSelector("span.title");
    private final By checkout = By.id("checkout");

    public CartPage(WebDriver driver) { super(driver); }
    public int itemCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(title));
        return driver.findElements(items).size();
    }
    public String title() { return text(title); }
    public boolean containsItem(String itemName) {
        return !driver.findElements(By.xpath("//div[@class='inventory_item_name' and normalize-space()='" + itemName + "']")).isEmpty();
    }
    public CheckoutPage checkout() {
        clickAndWait(checkout, ExpectedConditions.urlContains("checkout-step-one"));
        return new CheckoutPage(driver);
    }
}
