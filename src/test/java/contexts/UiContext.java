package contexts;

import org.openqa.selenium.WebDriver;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class UiContext {
    public record Users(
            String standard,
            String locked,
            String problem,
            String performance,
            String error,
            String visual,
            String password
    ) {}

    private final WebDriver driver;
    private final LoginPage loginPage;
    private final Users users = new Users(
            "standard_user",
            "locked_out_user",
            "problem_user",
            "performance_glitch_user",
            "error_user",
            "visual_user",
            "secret_sauce"
    );

    public UiContext(WebDriver driver) {
        this.driver = driver;
        this.loginPage = new LoginPage(driver).open();
    }

    public WebDriver driver() {
        return driver;
    }

    public Users users() {
        return users;
    }

    public LoginPage loginPage() {
        return loginPage;
    }

    public ProductsPage productsPage() {
        return new ProductsPage(driver);
    }

    public CartPage cartPage() {
        return new CartPage(driver);
    }

    public CheckoutPage checkoutPage() {
        return new CheckoutPage(driver);
    }
}
