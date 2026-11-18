package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import utils.ShippingAddress;

public class ShippingAddressPage extends BasePage {

    private static final String ANDROID_APP_ID = "com.saucelabs.mydemoapp.android:id/";
    private static final By ANDROID_HEADING = AppiumBy.id(ANDROID_APP_ID + "enterShippingAddressTV");
    private static final By ANDROID_NAME = AppiumBy.id(ANDROID_APP_ID + "fullNameET");
    private static final By ANDROID_ADDRESS = AppiumBy.id(ANDROID_APP_ID + "address1ET");
    private static final By ANDROID_CITY = AppiumBy.id(ANDROID_APP_ID + "cityET");
    private static final By ANDROID_STATE = AppiumBy.id(ANDROID_APP_ID + "stateET");
    private static final By ANDROID_ZIP = AppiumBy.id(ANDROID_APP_ID + "zipET");
    private static final By ANDROID_COUNTRY = AppiumBy.id(ANDROID_APP_ID + "countryET");
    private static final By ANDROID_PAYMENT = AppiumBy.accessibilityId("Saves user info for checkout");
    private static final By IOS_HEADING = AppiumBy.accessibilityId("Enter a shipping address");
    private static final By IOS_NAME = AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[1]");
    private static final By IOS_ADDRESS = AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[2]");
    private static final By IOS_CITY = AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[4]");
    private static final By IOS_ZIP = AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[5]");
    private static final By IOS_STATE = AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[6]");
    private static final By IOS_COUNTRY = AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[7]");
    private static final By IOS_PAYMENT = AppiumBy.accessibilityId("To Payment");

    private final By heading;

    public ShippingAddressPage(AppiumDriver driver) {
        super(driver);
        this.heading = isAndroid() ? ANDROID_HEADING : IOS_HEADING;
    }

    public boolean isDisplayed() {
        return isAndroid()
                ? isVisible(heading) && getText(heading).equals("Enter a shipping address")
                : isVisible(IOS_HEADING);
    }

    public PaymentPage enterAddressAndContinue(ShippingAddress address) {
        if (isAndroid()) {
            enterText(ANDROID_NAME, address.fullName());
            enterText(ANDROID_ADDRESS, address.street());
            enterText(ANDROID_CITY, address.city());
            enterText(ANDROID_ZIP, address.zipCode());
            enterText(ANDROID_STATE, address.state());
            enterText(ANDROID_COUNTRY, address.country());
            click(ANDROID_PAYMENT);
        } else {
            enterText(IOS_NAME, address.fullName());
            enterText(IOS_ADDRESS, address.street());
            enterText(IOS_CITY, address.city());
            scrollIntoView(IOS_ZIP);
            enterText(IOS_ZIP, address.zipCode());
            scrollIntoView(IOS_STATE);
            enterText(IOS_STATE, address.state());
            scrollIntoView(IOS_COUNTRY);
            enterText(IOS_COUNTRY, address.country());
            scrollIntoView(IOS_PAYMENT);
            click(IOS_PAYMENT);
        }
        return new PaymentPage(driver);
    }
}
