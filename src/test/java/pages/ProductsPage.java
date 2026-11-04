package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ProductsPage extends BasePage {

    private static final String ANDROID_APP_ID = "com.saucelabs.mydemoapp.android:id/";

    private static final By ANDROID_FIRST_PRODUCT = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"" + ANDROID_APP_ID + "productIV\").instance(0)");

    // titleTV is the product name on each catalog card; instance(0) is the first card.
    private static final By ANDROID_FIRST_PRODUCT_TITLE = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"" + ANDROID_APP_ID + "titleTV\").instance(0)");

    private static final By IOS_FIRST_PRODUCT = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"Catalog-screen\"`]/**/XCUIElementTypeCell[1]/XCUIElementTypeOther");

    // TODO (iOS): placeholder, not verified on a simulator yet.
    // Inspect the catalog screen with Appium Inspector and replace this locator.
    private static final By IOS_FIRST_PRODUCT_TITLE = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"Catalog-screen\"`]/**/XCUIElementTypeCell[1]/**/XCUIElementTypeStaticText[1]");

    private final By firstProduct;
    private final By firstProductTitle;

    public ProductsPage(AppiumDriver driver) {
        super(driver);
        this.firstProduct = isAndroid() ? ANDROID_FIRST_PRODUCT : IOS_FIRST_PRODUCT;
        this.firstProductTitle = isAndroid() ? ANDROID_FIRST_PRODUCT_TITLE : IOS_FIRST_PRODUCT_TITLE;
    }

    public boolean isDisplayed() {
        return isVisible(firstProduct);
    }

    public String getFirstProductTitle() {
        return getText(firstProductTitle);
    }

    public ProductDetailsPage openFirstProduct() {
        click(firstProduct);
        return new ProductDetailsPage(driver);
    }
}
