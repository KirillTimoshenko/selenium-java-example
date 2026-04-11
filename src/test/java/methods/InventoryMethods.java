package methods;

import contexts.UiContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InventoryMethods {
    public void addBackpack(UiContext context) {
        context.productsPage().addBackpack();
    }

    public void addBikeLight(UiContext context) {
        context.productsPage().addBikeLight();
    }

    public void sortLowToHigh(UiContext context) {
        context.productsPage().sortLowToHigh();
    }

    public void openCart(UiContext context) {
        context.productsPage().openCart();
    }

    public void resetAppState(UiContext context) {
        context.productsPage().resetAppState();
    }

    public void assertFirstVisiblePrice(UiContext context, String price) {
        assertEquals(price, context.productsPage().firstVisiblePrice());
    }

    public void assertCartBadge(UiContext context, String count) {
        assertTrue(context.productsPage().hasCartBadge());
        assertEquals(count, context.productsPage().cartBadgeText());
    }

    public void assertCartBadgeCleared(UiContext context) {
        assertFalse(context.productsPage().hasCartBadge());
    }
}
