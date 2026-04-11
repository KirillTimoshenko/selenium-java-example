package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends BasePage {
    private final By title = By.cssSelector("span.title");
    private final By first = By.id("first-name");
    private final By last = By.id("last-name");
    private final By zip = By.id("postal-code");
    private final By cont = By.id("continue");
    private final By finish = By.id("finish");
    private final By items = By.cssSelector(".cart_item");
    private final By total = By.cssSelector("div.summary_total_label");
    private final By done = By.cssSelector("h2.complete-header");
    private final By doneText = By.cssSelector("div.complete-text");
    private final By backHome = By.id("back-to-products");

    public CheckoutPage(WebDriver driver) { super(driver); }
    public String title() { return text(title); }
    public CheckoutPage fillCustomer(String f, String l, String z) {
        type(first, f);
        waitForValue(first, f);
        type(last, l);
        waitForValue(last, l);
        type(zip, z);
        waitForValue(zip, z);
        clickAndWait(cont, ExpectedConditions.urlContains("checkout-step-two"));
        return this;
    }
    public int itemCount() { return driver.findElements(items).size(); }
    public boolean containsItem(String itemName) {
        return !driver.findElements(By.xpath("//div[@class='inventory_item_name' and normalize-space()='" + itemName + "']")).isEmpty();
    }
    public String totalText() { return text(total); }
    public CheckoutPage finish() {
        clickAndWait(finish, ExpectedConditions.urlContains("checkout-complete"));
        return this;
    }
    public String successText() { return text(done); }
    public boolean completionTextVisible() { return isPresent(doneText); }
    public boolean backHomeVisible() { return isPresent(backHome); }
}
