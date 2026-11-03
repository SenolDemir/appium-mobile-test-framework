package pages;


import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ProductDetailsPage extends BasePage {

    private static final By ANDROID_PRODUCT_TITLE =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV");


    private static final By IOS_PRODUCT_TITLE = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"ProductDetails-screen\"`]/**/XCUIElementTypeScrollView/XCUIElementTypeOther[1]");

    private final By productTitle;

    public ProductDetailsPage(AppiumDriver driver) {
        super(driver);
        this.productTitle = isAndroid() ? ANDROID_PRODUCT_TITLE : IOS_PRODUCT_TITLE;
    }

    public boolean isDisplayed() {
        return isVisible(productTitle);
    }

    public String getProductTitle() {
        return getText(productTitle);
    }
}
