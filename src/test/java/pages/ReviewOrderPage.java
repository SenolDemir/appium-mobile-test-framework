package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ReviewOrderPage extends BasePage {

    private static final String ANDROID_APP_ID = "com.saucelabs.mydemoapp.android:id/";
    private static final By ANDROID_HEADING = AppiumBy.id(ANDROID_APP_ID + "enterShippingAddressTV");
    private static final By ANDROID_PRODUCT_NAME = AppiumBy.id(ANDROID_APP_ID + "titleTV");
    private static final By ANDROID_PRODUCT_PRICE = AppiumBy.id(ANDROID_APP_ID + "priceTV");
    private static final By ANDROID_NAME = AppiumBy.id(ANDROID_APP_ID + "fullNameTV");
    private static final By ANDROID_ADDRESS = AppiumBy.id(ANDROID_APP_ID + "addressTV");
    private static final By ANDROID_CITY = AppiumBy.id(ANDROID_APP_ID + "cityTV");
    private static final By ANDROID_COUNTRY = AppiumBy.id(ANDROID_APP_ID + "countryTV");
    private static final By ANDROID_ITEM_COUNT = AppiumBy.id(ANDROID_APP_ID + "itemNumberTV");
    private static final By ANDROID_PLACE_ORDER = AppiumBy.accessibilityId("Completes the process of checkout");
    private static final By IOS_HEADING = AppiumBy.accessibilityId("Review your order");
    private static final By IOS_PRODUCT_NAME = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeTable/XCUIElementTypeCell[1]/XCUIElementTypeStaticText[1]");
    private static final By IOS_PRODUCT_PRICE = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeTable/XCUIElementTypeCell[1]/XCUIElementTypeStaticText[2]");
    private static final By IOS_NAME = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeTable/XCUIElementTypeStaticText[2]");
    private static final By IOS_ADDRESS = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeTable/XCUIElementTypeStaticText[10]");
    private static final By IOS_CITY = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeTable/XCUIElementTypeStaticText[11]");
    private static final By IOS_COUNTRY = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeTable/XCUIElementTypeStaticText[12]");
    // iOS shows the total line as e.g. "1item" (no space, not pluralized), unlike Android's "1 Items".
    private static final By IOS_ITEM_COUNT = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeStaticText[`label MATCHES \"[0-9]+item\"`]");
    private static final By IOS_PLACE_ORDER = AppiumBy.accessibilityId("Place Order");

    private final By heading;
    private final By productName;
    private final By productPrice;
    private final By name;
    private final By address;
    private final By city;
    private final By country;
    private final By placeOrder;

    public ReviewOrderPage(AppiumDriver driver) {
        super(driver);
        this.heading = isAndroid() ? ANDROID_HEADING : IOS_HEADING;
        this.productName = isAndroid() ? ANDROID_PRODUCT_NAME : IOS_PRODUCT_NAME;
        this.productPrice = isAndroid() ? ANDROID_PRODUCT_PRICE : IOS_PRODUCT_PRICE;
        this.name = isAndroid() ? ANDROID_NAME : IOS_NAME;
        this.address = isAndroid() ? ANDROID_ADDRESS : IOS_ADDRESS;
        this.city = isAndroid() ? ANDROID_CITY : IOS_CITY;
        this.country = isAndroid() ? ANDROID_COUNTRY : IOS_COUNTRY;
        this.placeOrder = isAndroid() ? ANDROID_PLACE_ORDER : IOS_PLACE_ORDER;
    }

    public boolean isDisplayed() {
        return isVisible(heading) && getText(heading).equals("Review your order");
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public String getFullName() {
        return getText(name);
    }

    public String getStreet() {
        return getText(address);
    }

    public String getCityAndState() {
        return normalizeCommaSpacing(getText(city));
    }

    public String getCountryAndZip() {
        return normalizeCommaSpacing(getText(country));
    }

    // iOS renders these fields as "city,state" with no space after the comma, unlike Android's
    // "city, state"; normalize so callers get a consistent format on both platforms.
    private String normalizeCommaSpacing(String text) {
        return isAndroid() ? text : text.replaceAll(",(?!\\s)", ", ");
    }

    public String getItemCount() {
        if (!isAndroid()) {
            return getText(IOS_ITEM_COUNT);
        }
        return getText(ANDROID_ITEM_COUNT);
    }

    public OrderCompletePage placeOrder() {
        click(placeOrder);
        return new OrderCompletePage(driver);
    }
}
