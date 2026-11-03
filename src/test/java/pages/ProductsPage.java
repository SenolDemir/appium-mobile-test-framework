package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ProductsPage extends BasePage {

    private static final String ANDROID_APP_ID = "com.saucelabs.mydemoapp.android:id/";

    private static final By ANDROID_FIRST_PRODUCT = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"" + ANDROID_APP_ID + "productIV\").instance(0)");

    private static final By IOS_FIRST_PRODUCT = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"Catalog-screen\"`]/**/XCUIElementTypeCell[1]/XCUIElementTypeOther");

    private final By firstProduct;

    public ProductsPage(AppiumDriver driver) {
        super(driver);
        this.firstProduct = isAndroid() ? ANDROID_FIRST_PRODUCT : IOS_FIRST_PRODUCT;
    }

    public boolean isDisplayed() {
        return isVisible(firstProduct);
    }

    public ProductDetailsPage openFirstProduct() {
        click(firstProduct);
        return new ProductDetailsPage(driver);
    }
}
