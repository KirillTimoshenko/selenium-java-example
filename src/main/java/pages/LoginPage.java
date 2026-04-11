package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.Config;

public class LoginPage extends BasePage {
    private final By user = By.id("user-name");
    private final By pass = By.id("password");
    private final By login = By.id("login-button");
    private final By error = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) { super(driver); }
    public LoginPage open() { driver.get(Config.BASE_URL); return this; }
    public LoginPage loginAs(String username, String password) {
        type(user, username); type(pass, password); click(login); return this;
    }
    public ProductsPage loginValid(String username, String password) {
        loginAs(username, password); return new ProductsPage(driver);
    }
    public String getError() { return text(error); }
    public boolean isLoaded() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(login));
            return isPresent(user) && isPresent(pass);
        } catch (TimeoutException e) {
            return false;
        }
    }
}
