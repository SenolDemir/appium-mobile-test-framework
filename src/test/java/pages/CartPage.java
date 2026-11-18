package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.support.ui.ExpectedConditions;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Locale;

public class CartPage extends BasePage {

    private static final String ANDROID_APP_ID = "com.saucelabs.mydemoapp.android:id/";
    private static final By ANDROID_HEADING = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"" + ANDROID_APP_ID + "productTV\").text(\"My Cart\")");
    private static final By ANDROID_PRODUCT_NAME = AppiumBy.id(ANDROID_APP_ID + "titleTV");
    private static final By ANDROID_PRODUCT_PRICE = AppiumBy.id(ANDROID_APP_ID + "priceTV");
    private static final By ANDROID_QUANTITY = AppiumBy.id(ANDROID_APP_ID + "noTV");
    private static final By ANDROID_COLOR = AppiumBy.accessibilityId("Displays color of selected product");
    private static final By ANDROID_CHECKOUT = AppiumBy.accessibilityId("Confirms products for checkout");
    private static final By IOS_HEADING = AppiumBy.accessibilityId("My Cart");
    private static final By IOS_PRODUCT_NAME = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"Cart-screen\"`]/**/XCUIElementTypeStaticText[`label BEGINSWITH \"Sauce Labs Backpack\"`]");
    private static final By IOS_PRODUCT_PRICE = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"Cart-screen\"`]/**/XCUIElementTypeStaticText[`label BEGINSWITH \"$\"`]");
    private static final By IOS_QUANTITY = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"Cart-screen\"`]/**/XCUIElementTypeStaticText[`label == \"1\"`]");
    private static final By IOS_COLOR = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"Cart-screen\"`]/**/XCUIElementTypeStaticText[`label == \"Blue\"`]");
    private static final By IOS_CHECKOUT = AppiumBy.accessibilityId("Proceed To Checkout");

    private final By heading;
    private final By productName;
    private final By productPrice;
    private final By quantity;
    private final By checkout;

    public CartPage(AppiumDriver driver) {
        super(driver);
        this.heading = isAndroid() ? ANDROID_HEADING : IOS_HEADING;
        this.productName = isAndroid() ? ANDROID_PRODUCT_NAME : IOS_PRODUCT_NAME;
        this.productPrice = isAndroid() ? ANDROID_PRODUCT_PRICE : IOS_PRODUCT_PRICE;
        this.quantity = isAndroid() ? ANDROID_QUANTITY : IOS_QUANTITY;
        this.checkout = isAndroid() ? ANDROID_CHECKOUT : IOS_CHECKOUT;
    }

    public boolean isDisplayed() {
        return isVisible(heading);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public int getQuantity() {
        return Integer.parseInt(getText(quantity).trim());
    }

    public String getProductColor() {
        if (!isAndroid()) {
            return getText(IOS_COLOR);
        }
        byte[] png = wait.until(ExpectedConditions.visibilityOfElementLocated(ANDROID_COLOR))
                .getScreenshotAs(OutputType.BYTES);
        try {
            var image = ImageIO.read(new ByteArrayInputStream(png));
            if (image == null || image.getWidth() == 0 || image.getHeight() == 0) {
                throw new IllegalStateException("Could not decode the cart color swatch");
            }
            Color color = new Color(image.getRGB(image.getWidth() / 2, image.getHeight() / 2));
            float[] hsb = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
            if (hsb[0] >= 190f / 360 && hsb[0] <= 250f / 360 && hsb[1] >= 0.4f && hsb[2] >= 0.3f) {
                return "blue";
            }
            return String.format(Locale.ROOT, "unrecognized color #%02x%02x%02x",
                    color.getRed(), color.getGreen(), color.getBlue());
        } catch (IOException e) {
            throw new IllegalStateException("Could not read the cart color swatch", e);
        }
    }

    public LoginPage proceedToCheckout() {
        click(checkout);
        return new LoginPage(driver);
    }
}
