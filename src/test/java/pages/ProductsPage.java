package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ProductsPage extends BasePage {

    private static final String APP_ID = "com.saucelabs.mydemoapp.android:id/";

    private final By firstProductImage = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"" + APP_ID + "productIV\").instance(0)");

    public ProductsPage(AppiumDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return isVisible(firstProductImage);
    }

    public ProductDetailsPage openFirstProduct() {
        click(firstProductImage);
        return new ProductDetailsPage(driver);
    }


}
