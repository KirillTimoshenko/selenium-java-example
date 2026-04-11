package methods;

import contexts.UiContext;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AuthMethods {
    public void login(UiContext context, String username, String password) {
        context.loginPage().loginAs(username, password);
    }

    public void login(UiContext context, String username) {
        login(context, username, context.users().password());
    }

    public void loginAsStandardUser(UiContext context) {
        login(context, context.users().standard());
    }

    public void assertOnProductsPage(UiContext context) {
        assertTrue(context.productsPage().getTitle().contains("Products"));
    }

    public void assertLoginError(UiContext context, String message) {
        assertTrue(context.loginPage().getError().contains(message));
    }

    public void assertLoginPageLoaded(UiContext context) {
        assertTrue(context.loginPage().isLoaded());
    }
}
