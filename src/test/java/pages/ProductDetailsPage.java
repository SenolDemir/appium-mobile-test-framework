package pages;


import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ProductDetailsPage extends BasePage {

    private final By productTitle = AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV");

    public ProductDetailsPage(AppiumDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return isVisible(productTitle);
    }

    public String getProductTitle() {
        return getText(productTitle);
    }
}
