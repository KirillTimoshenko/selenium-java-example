package tests;

import contexts.UiContext;
import io.qameta.allure.Attachment;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import methods.AuthMethods;
import methods.CartMethods;
import methods.CheckoutMethods;
import methods.InventoryMethods;
import utils.DriverFactory;

public abstract class BaseUiTest {
    protected WebDriver driver;
    protected UiContext context;
    protected AuthMethods authMethods;
    protected InventoryMethods inventoryMethods;
    protected CartMethods cartMethods;
    protected CheckoutMethods checkoutMethods;

    @BeforeEach
    void setup() {
        driver = DriverFactory.createDriver();
        context = new UiContext(driver);
        authMethods = new AuthMethods();
        inventoryMethods = new InventoryMethods();
        cartMethods = new CartMethods();
        checkoutMethods = new CheckoutMethods();
    }

    @AfterEach
    void tearDown() {
        attachScreenshot();
        if (driver != null) driver.quit();
    }

    @Attachment(value = "Final screenshot", type = "image/png")
    byte[] attachScreenshot() {
        return driver == null ? new byte[0] : ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}
