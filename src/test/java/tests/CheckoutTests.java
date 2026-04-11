package tests;

import org.junit.jupiter.api.Test;

class CheckoutTests extends BaseUiTest {

    @Test
    void standardUserCanCompleteCheckout() {
        authMethods.loginAsStandardUser(context);
        inventoryMethods.addBackpack(context);
        inventoryMethods.addBikeLight(context);
        inventoryMethods.openCart(context);
        cartMethods.assertOnCartPage(context);
        cartMethods.assertCartItemCount(context, 2);
        cartMethods.assertCartContains(context, "Sauce Labs Backpack");
        cartMethods.assertCartContains(context, "Sauce Labs Bike Light");
        cartMethods.proceedToCheckout(context);
        checkoutMethods.assertOnCheckoutInfoPage(context);
        checkoutMethods.fillCheckoutInfo(context, "Marcelo", "Costa", "28001");
        checkoutMethods.assertOnCheckoutOverviewPage(context);
        checkoutMethods.assertCheckoutOverviewItemCount(context, 2);
        checkoutMethods.assertCheckoutOverviewContains(context, "Sauce Labs Backpack");
        checkoutMethods.assertCheckoutOverviewContains(context, "Sauce Labs Bike Light");
        checkoutMethods.assertCheckoutTotalContains(context, "Total");
        checkoutMethods.finishCheckout(context);
        checkoutMethods.assertOrderConfirmation(context);
    }

    @Test
    void sortingLowToHighReordersInventory() {
        authMethods.loginAsStandardUser(context);
        inventoryMethods.sortLowToHigh(context);
        inventoryMethods.assertFirstVisiblePrice(context, "$7.99");
    }

    @Test
    void cartRetainsSelectedItems() {
        authMethods.loginAsStandardUser(context);
        inventoryMethods.addBackpack(context);
        inventoryMethods.addBikeLight(context);
        inventoryMethods.openCart(context);
        cartMethods.assertCartItemCount(context, 2);
    }

    @Test
    void resetAppStateClearsCartBadge() {
        authMethods.loginAsStandardUser(context);
        inventoryMethods.addBackpack(context);
        inventoryMethods.assertCartBadge(context, "1");
        inventoryMethods.resetAppState(context);
        inventoryMethods.assertCartBadgeCleared(context);
    }
}
