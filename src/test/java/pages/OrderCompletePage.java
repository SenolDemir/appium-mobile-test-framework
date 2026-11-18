package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class OrderCompletePage extends BasePage {

    private static final By ANDROID_HEADING = AppiumBy.id("com.saucelabs.mydemoapp.android:id/completeTV");
    private static final By ANDROID_CONTINUE = AppiumBy.accessibilityId("Tap to open catalog");
    private static final By IOS_HEADING = AppiumBy.accessibilityId("Checkout Complete");
    private static final By IOS_CONTINUE = AppiumBy.accessibilityId("ContinueShopping");
    private final By heading;
    private final By continueShopping;

    public OrderCompletePage(AppiumDriver driver) {
        super(driver);
        this.heading = isAndroid() ? ANDROID_HEADING : IOS_HEADING;
        this.continueShopping = isAndroid() ? ANDROID_CONTINUE : IOS_CONTINUE;
    }

    public boolean isDisplayed() {
        return isVisible(heading) && getText(heading).equals("Checkout Complete");
    }

    public ProductsPage continueShopping() {
        click(continueShopping);
        return new ProductsPage(driver);
    }
}
