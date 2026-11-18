package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.CardDetails;

public class PaymentPage extends BasePage {

    private static final String ANDROID_APP_ID = "com.saucelabs.mydemoapp.android:id/";
    private static final By ANDROID_HEADING = AppiumBy.id(ANDROID_APP_ID + "enterPaymentMethodTV");
    private static final By ANDROID_NAME = AppiumBy.id(ANDROID_APP_ID + "nameET");
    private static final By ANDROID_CARD_NUMBER = AppiumBy.id(ANDROID_APP_ID + "cardNumberET");
    private static final By ANDROID_EXPIRY = AppiumBy.id(ANDROID_APP_ID + "expirationDateET");
    private static final By ANDROID_CVV = AppiumBy.id(ANDROID_APP_ID + "securityCodeET");
    private static final By ANDROID_SAME_BILLING = AppiumBy.id(ANDROID_APP_ID + "billingAddressCB");
    private static final By ANDROID_REVIEW = AppiumBy.accessibilityId(
            "Saves payment info and launches screen to review checkout data");
    private static final By IOS_HEADING = AppiumBy.accessibilityId("Enter a payment method");
    private static final By IOS_NAME = AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[1]");
    private static final By IOS_CARD_NUMBER = AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[2]");
    private static final By IOS_EXPIRY = AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[3]");
    private static final By IOS_CVV = AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[4]");
    // The checkbox keeps this accessibility id regardless of checked state; state is read via
    // isSelected()/the "value" attribute, same pattern as the blue color swatch on iOS.
    private static final By IOS_SAME_BILLING = AppiumBy.accessibilityId("CheckBoxUnselected Icons");
    private static final By IOS_REVIEW = AppiumBy.accessibilityId("Review Order");

    private final By heading;
    private final By name;
    private final By cardNumber;
    private final By expiry;
    private final By cvv;
    private final By review;

    public PaymentPage(AppiumDriver driver) {
        super(driver);
        this.heading = isAndroid() ? ANDROID_HEADING : IOS_HEADING;
        this.name = isAndroid() ? ANDROID_NAME : IOS_NAME;
        this.cardNumber = isAndroid() ? ANDROID_CARD_NUMBER : IOS_CARD_NUMBER;
        this.expiry = isAndroid() ? ANDROID_EXPIRY : IOS_EXPIRY;
        this.cvv = isAndroid() ? ANDROID_CVV : IOS_CVV;
        this.review = isAndroid() ? ANDROID_REVIEW : IOS_REVIEW;
    }

    public boolean isDisplayed() {
        return isVisible(heading);
    }

    public boolean isBillingSameAsShipping() {
        if (!isAndroid()) {
            return wait.until(ExpectedConditions.presenceOfElementLocated(IOS_SAME_BILLING)).isSelected();
        }
        return Boolean.parseBoolean(wait.until(ExpectedConditions.visibilityOfElementLocated(ANDROID_SAME_BILLING))
                .getAttribute("checked"));
    }

    public void setBillingSameAsShipping(boolean sameAsShipping) {
        if (isBillingSameAsShipping() != sameAsShipping) {
            clickPresent(isAndroid() ? ANDROID_SAME_BILLING : IOS_SAME_BILLING);
        }
    }

    public void enterCardDetails(String cardholder, CardDetails card) {
        enterText(name, cardholder);
        enterText(cardNumber, card.number());
        enterText(expiry, card.expiry());
        enterText(cvv, card.cvv());
    }

    public ReviewOrderPage reviewOrder() {
        if (!isAndroid()) {
            scrollIntoView(review);
        }
        click(review);
        return new ReviewOrderPage(driver);
    }
}
