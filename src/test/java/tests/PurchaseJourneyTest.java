package tests;

import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.OrderCompletePage;
import pages.PaymentPage;
import pages.ProductDetailsPage;
import pages.ProductsPage;
import pages.ReviewOrderPage;
import pages.ShippingAddressPage;
import utils.ConfigReader;
import utils.ShippingAddress;
import utils.TestData;

import java.math.BigDecimal;

public class PurchaseJourneyTest extends BaseTest {

    @Test(
            groups = {"smoke", "regression"},
            description = "Purchase the first product"
    )
    public void purchaseFirstProduct() {
        ShippingAddress address = ShippingAddress.random();
        ProductsPage products = new ProductsPage(driver);
        Assert.assertTrue(products.isDisplayed(), "Products page not displayed");
        assertProductName(products.getFirstProductTitle());

        // Select the first product and verify details
        ProductDetailsPage details = products.openFirstProduct();
        Assert.assertTrue(details.isDisplayed(), "Product details page not displayed");
        assertProductName(details.getProductTitle());
        assertPrice(details.getProductPrice(), TestData.PRODUCT_PRICE);
        details.selectBlueColor();
        Assert.assertTrue(details.isBlueColorSelected(), "Blue color should be selected");
        details.addToCart();
        Assert.assertEquals(Integer.parseInt(details.getCartBadgeText().trim()), TestData.QUANTITY);

        // Verify cart contents and proceed to checkout
        CartPage cart = details.openCart();
        Assert.assertTrue(cart.isDisplayed(), "Cart page not displayed");
        assertProductName(cart.getProductName());
        assertPrice(cart.getProductPrice(), TestData.PRODUCT_PRICE);
        Assert.assertEquals(cart.getProductColor().toLowerCase(), TestData.PRODUCT_COLOUR);
        Assert.assertEquals(cart.getQuantity(), TestData.QUANTITY);

        // Login to the app to proceed to checkout
        LoginPage login = cart.proceedToCheckout();
        Assert.assertTrue(login.isDisplayed(), "Checkout login page not displayed");
        ShippingAddressPage shipping = login.loginForCheckout(
                ConfigReader.get("login.username"), ConfigReader.get("login.password"));
        Assert.assertTrue(shipping.isDisplayed(), "Shipping address page not displayed");

        // Enter shipping address and verify billing address defaults to shipping address
        PaymentPage payment = shipping.enterAddressAndContinue(address);
        Assert.assertTrue(payment.isDisplayed(), "Payment page not displayed");
        payment.setBillingSameAsShipping(true);
        Assert.assertTrue(payment.isBillingSameAsShipping(),
                "Billing should default to the shipping address");
        payment.enterCardDetails(address.fullName(), TestData.CARD);
        Assert.assertTrue(payment.isBillingSameAsShipping(),
                "Billing should remain the shipping address");

        // Review order details and place the order
        ReviewOrderPage review = payment.reviewOrder();
        Assert.assertTrue(review.isDisplayed(), "Review order page not displayed");
        assertProductName(review.getProductName());
        assertPrice(review.getProductPrice(), TestData.PRODUCT_PRICE);
        String expectedItemCount = driver instanceof AndroidDriver
                ? TestData.QUANTITY + " Items"
                : TestData.QUANTITY + "item";
        Assert.assertEquals(review.getItemCount(), expectedItemCount);
        Assert.assertEquals(review.getFullName(), address.fullName());
        Assert.assertEquals(review.getStreet(), address.street());
        Assert.assertEquals(review.getCityAndState(), address.city() + ", " + address.state());
        Assert.assertEquals(review.getCountryAndZip(), address.country() + ", " + address.zipCode());

        // Place the order and verify completion
        OrderCompletePage complete = review.placeOrder();
        Assert.assertTrue(complete.isDisplayed(), "Order completion page not displayed");
        Assert.assertTrue(complete.continueShopping().isDisplayed(), "Products page not displayed after checkout");
    }

    private static void assertPrice(String displayedPrice, String expectedPrice) {
        Assert.assertTrue(displayedPrice.matches("\\$\\s*\\d+(?:\\.\\d{2})"),
                "Unexpected price format: " + displayedPrice);
        BigDecimal actual = new BigDecimal(displayedPrice.replace("$", "").trim());
        Assert.assertEquals(actual.compareTo(new BigDecimal(expectedPrice)), 0, "Incorrect product price");
    }

    private static void assertProductName(String displayedName) {
        Assert.assertTrue(displayedName.equals(TestData.PRODUCT_NAME)
                        || displayedName.startsWith(TestData.PRODUCT_NAME + " - "),
                "Unexpected product name: " + displayedName);
    }

}
