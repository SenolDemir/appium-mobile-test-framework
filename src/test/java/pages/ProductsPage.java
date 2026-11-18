package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

public class ProductsPage extends BasePage {

    private static final String ANDROID_APP_ID = "com.saucelabs.mydemoapp.android:id/";

    private static final By ANDROID_FIRST_PRODUCT = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"" + ANDROID_APP_ID + "productIV\").instance(0)");

    // titleTV is the product name on each catalog card; instance(0) is the first card.
    private static final By ANDROID_FIRST_PRODUCT_TITLE = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"" + ANDROID_APP_ID + "titleTV\").instance(0)");

    private static final By IOS_FIRST_PRODUCT = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"ProductItem\"`][1]/XCUIElementTypeImage");

    private static final By IOS_FIRST_PRODUCT_TITLE = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"ProductItem\"`][1]/XCUIElementTypeStaticText[1]");
    private static final By ANDROID_CART_BADGE = AppiumBy.id(ANDROID_APP_ID + "cartTV");
    private static final By IOS_CART_BADGE = AppiumBy.accessibilityId("Cart-tab-item");

    private final By firstProduct;
    private final By firstProductTitle;
    private final By cartBadge;

    public ProductsPage(AppiumDriver driver) {
        super(driver);
        this.firstProduct = isAndroid() ? ANDROID_FIRST_PRODUCT : IOS_FIRST_PRODUCT;
        this.firstProductTitle = isAndroid() ? ANDROID_FIRST_PRODUCT_TITLE : IOS_FIRST_PRODUCT_TITLE;
        this.cartBadge = isAndroid() ? ANDROID_CART_BADGE : IOS_CART_BADGE;
    }

    public boolean isDisplayed() {
        if (!isAndroid()) {
            try {
                dismissIosSavePasswordPromptIfPresent(firstProduct);
            } catch (TimeoutException e) {
                return false;
            }
        }
        return isVisible(firstProduct);
    }

    public String getFirstProductTitle() {
        return getText(firstProductTitle);
    }

    public boolean hasCartBadge() {
        return driver.findElements(cartBadge).stream()
                .anyMatch(element -> element.isDisplayed()
                        && !element.getText().isBlank()
                        && !"0".equals(element.getText().trim()));
    }

    public ProductDetailsPage openFirstProduct() {
        click(firstProduct);
        return new ProductDetailsPage(driver);
    }
}
