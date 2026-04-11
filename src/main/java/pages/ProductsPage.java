package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class ProductsPage extends BasePage {
    private final By title = By.cssSelector("span.title");
    private final By cart = By.cssSelector("a.shopping_cart_link");
    private final By sort = By.cssSelector("select[data-test='product-sort-container']");
    private final By firstItemAdd = By.id("add-to-cart-sauce-labs-backpack");
    private final By bikeLightAdd = By.id("add-to-cart-sauce-labs-bike-light");
    private final By firstItemRemove = By.id("remove-sauce-labs-backpack");
    private final By bikeLightRemove = By.id("remove-sauce-labs-bike-light");
    private final By priceFirst = By.cssSelector(".inventory_item_price");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By menu = By.id("react-burger-menu-btn");
    private final By closeMenu = By.id("react-burger-cross-btn");
    private final By reset = By.id("reset_sidebar_link");
    private final By logout = By.id("logout_sidebar_link");

    public ProductsPage(WebDriver driver) { super(driver); }
    public String getTitle() { return text(title); }
    public ProductsPage addBackpack() {
        clickAndWait(firstItemAdd, ExpectedConditions.visibilityOfElementLocated(firstItemRemove));
        return this;
    }
    public ProductsPage addBikeLight() {
        clickAndWait(bikeLightAdd, ExpectedConditions.visibilityOfElementLocated(bikeLightRemove));
        return this;
    }
    public CartPage openCart() {
        clickAndWait(cart, ExpectedConditions.urlContains("cart"));
        return new CartPage(driver);
    }
    public ProductsPage sortLowToHigh() {
        new Select(wait.until(driver -> driver.findElement(sort))).selectByValue("lohi");
        return this;
    }
    public String firstVisiblePrice() { return text(priceFirst); }
    public boolean hasCartBadge() { return isPresent(cartBadge); }
    public boolean cartBadgeAbsent() { return waitForAbsent(cartBadge); }
    public String cartBadgeText() { return text(cartBadge); }
    public ProductsPage resetAppState() {
        clickAndWait(menu, ExpectedConditions.visibilityOfElementLocated(reset));
        jsClick(reset);
        wait.until(ExpectedConditions.numberOfElementsToBe(cartBadge, 0));
        if (isPresent(closeMenu)) {
            clickWithJsFallback(closeMenu);
        }
        return this;
    }
    public LoginPage logout() {
        clickAndWait(menu, ExpectedConditions.visibilityOfElementLocated(logout));
        clickAndWait(logout, ExpectedConditions.not(ExpectedConditions.urlContains("inventory")));
        return new LoginPage(driver);
    }
}
