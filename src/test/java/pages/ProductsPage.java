package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductsPage extends BasePage {

    private static final String ANDROID_APP_ID = "com.saucelabs.mydemoapp.android:id/";

    private static final By ANDROID_FIRST_PRODUCT = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"" + ANDROID_APP_ID + "productIV\").instance(0)");

    // titleTV is the product name on each catalog card; instance(0) is the first card.
    private static final By ANDROID_FIRST_PRODUCT_TITLE = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"" + ANDROID_APP_ID + "titleTV\").instance(0)");

    private static final By IOS_FIRST_PRODUCT = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"Catalog-screen\"`]/**/XCUIElementTypeCell[1]/XCUIElementTypeOther");

    private static final By IOS_FIRST_PRODUCT_TITLE = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"Catalog-screen\"`]/**/XCUIElementTypeCell[1]/**/XCUIElementTypeStaticText[1]");
    private static final By IOS_SAVE_PASSWORD_NOT_NOW = AppiumBy.accessibilityId("Not Now");

    private final By firstProduct;
    private final By firstProductTitle;

    public ProductsPage(AppiumDriver driver) {
        super(driver);
        this.firstProduct = isAndroid() ? ANDROID_FIRST_PRODUCT : IOS_FIRST_PRODUCT;
        this.firstProductTitle = isAndroid() ? ANDROID_FIRST_PRODUCT_TITLE : IOS_FIRST_PRODUCT_TITLE;
    }

    public boolean isDisplayed() {
        if (!isAndroid()) {
            try {
                wait.until(ExpectedConditions.or(
                        ExpectedConditions.visibilityOfElementLocated(firstProduct),
                        ExpectedConditions.visibilityOfElementLocated(IOS_SAVE_PASSWORD_NOT_NOW)));
            } catch (TimeoutException e) {
                return false;
            }
            if (driver.findElements(IOS_SAVE_PASSWORD_NOT_NOW).stream()
                    .anyMatch(element -> element.isDisplayed())) {
                click(IOS_SAVE_PASSWORD_NOT_NOW);
            }
        }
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
