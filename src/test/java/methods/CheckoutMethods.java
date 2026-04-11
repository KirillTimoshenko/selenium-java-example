package methods;

import contexts.UiContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CheckoutMethods {
    public void assertOnCheckoutInfoPage(UiContext context) {
        assertEquals("Checkout: Your Information", context.checkoutPage().title());
    }

    public void fillCheckoutInfo(UiContext context, String firstName, String lastName, String postalCode) {
        context.checkoutPage().fillCustomer(firstName, lastName, postalCode);
    }

    public void assertOnCheckoutOverviewPage(UiContext context) {
        assertEquals("Checkout: Overview", context.checkoutPage().title());
    }

    public void assertCheckoutOverviewItemCount(UiContext context, int count) {
        assertEquals(count, context.checkoutPage().itemCount());
    }

    public void assertCheckoutOverviewContains(UiContext context, String itemName) {
        assertTrue(context.checkoutPage().containsItem(itemName));
    }

    public void assertCheckoutTotalContains(UiContext context, String text) {
        assertTrue(context.checkoutPage().totalText().contains(text));
    }

    public void finishCheckout(UiContext context) {
        context.checkoutPage().finish();
    }

    public void assertOrderConfirmation(UiContext context) {
        assertEquals("Thank you for your order!", context.checkoutPage().successText());
        assertTrue(context.checkoutPage().completionTextVisible());
        assertTrue(context.checkoutPage().backHomeVisible());
    }
}
