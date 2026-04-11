package tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LoginTests extends BaseUiTest {

    @Test
    void standardUserCanLoginAndLogout() {
        authMethods.loginAsStandardUser(context);
        authMethods.assertOnProductsPage(context);
        context.productsPage().logout();
        authMethods.assertLoginPageLoaded(context);
    }

    @Test
    void lockedOutUserSeesExpectedError() {
        authMethods.login(context, context.users().locked());
        authMethods.assertLoginError(context, "locked out");
    }

    @Test
    void wrongPasswordShowsValidationMessage() {
        authMethods.login(context, context.users().standard(), "bad_password");
        authMethods.assertLoginError(context, "Username and password do not match");
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "standard_user",
            "problem_user",
            "performance_glitch_user",
            "error_user",
            "visual_user"
    })
    void acceptedUsersCanAddAnItemToCart(String username) {
        authMethods.login(context, username);
        authMethods.assertOnProductsPage(context);
        inventoryMethods.addBackpack(context);
        inventoryMethods.assertCartBadge(context, "1");
    }
}
