package methods;

import contexts.UiContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartMethods {
    public void assertOnCartPage(UiContext context) {
        assertEquals("Your Cart", context.cartPage().title());
    }

    public void assertCartItemCount(UiContext context, int count) {
        assertEquals(count, context.cartPage().itemCount());
    }

    public void assertCartContains(UiContext context, String itemName) {
        assertTrue(context.cartPage().containsItem(itemName));
    }

    public void proceedToCheckout(UiContext context) {
        context.cartPage().checkout();
    }
}
