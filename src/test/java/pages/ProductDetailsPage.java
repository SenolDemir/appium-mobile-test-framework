package pages;


import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ProductDetailsPage extends BasePage {

    private static final String ANDROID_APP_ID = "com.saucelabs.mydemoapp.android:id/";
    private static final By ANDROID_PRODUCT_TITLE = AppiumBy.id(ANDROID_APP_ID + "productTV");
    private static final By ANDROID_PRODUCT_PRICE = AppiumBy.id(ANDROID_APP_ID + "priceTV");
    private static final By ANDROID_BLUE_COLOR = AppiumBy.accessibilityId("Blue color");
    private static final By ANDROID_SELECTED_COLOR_INDICATOR = AppiumBy.id(ANDROID_APP_ID + "aroundIV");
    private static final By ANDROID_QUANTITY = AppiumBy.id(ANDROID_APP_ID + "counterTV");
    private static final By ANDROID_INCREMENT = AppiumBy.id(ANDROID_APP_ID + "plusIV");
    private static final By ANDROID_DECREMENT = AppiumBy.id(ANDROID_APP_ID + "minusIV");
    private static final By ANDROID_ADD_TO_CART = AppiumBy.id(ANDROID_APP_ID + "cartBt");
    private static final By ANDROID_CART_BADGE = AppiumBy.id(ANDROID_APP_ID + "cartTV");

    private static final By IOS_PRODUCT_TITLE = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"ProductDetails-screen\"`]/**/XCUIElementTypeStaticText[1]");
    private static final By IOS_PRODUCT_PRICE = AppiumBy.iOSClassChain(
            "**/XCUIElementTypeOther[`name == \"ProductDetails-screen\"`]/**/XCUIElementTypeStaticText[2]");
    private static final By IOS_BLUE_COLOR = AppiumBy.accessibilityId("blue");
    private static final By IOS_QUANTITY = AppiumBy.accessibilityId("Quantity");
    private static final By IOS_INCREMENT = AppiumBy.accessibilityId("Increase quantity");
    private static final By IOS_DECREMENT = AppiumBy.accessibilityId("Decrease quantity");
    private static final By IOS_ADD_TO_CART = AppiumBy.accessibilityId("Add To Cart");
    private static final By IOS_CART_BADGE = AppiumBy.accessibilityId("Cart");

    private final By productTitle;
    private final By productPrice;
    private final By blueColor;
    private final By selectedColorIndicator;
    private final By quantity;
    private final By increment;
    private final By decrement;
    private final By addToCartButton;
    private final By cartBadge;

    public ProductDetailsPage(AppiumDriver driver) {
        super(driver);
        this.productTitle = isAndroid() ? ANDROID_PRODUCT_TITLE : IOS_PRODUCT_TITLE;
        this.productPrice = isAndroid() ? ANDROID_PRODUCT_PRICE : IOS_PRODUCT_PRICE;
        this.blueColor = isAndroid() ? ANDROID_BLUE_COLOR : IOS_BLUE_COLOR;
        this.selectedColorIndicator = ANDROID_SELECTED_COLOR_INDICATOR;
        this.quantity = isAndroid() ? ANDROID_QUANTITY : IOS_QUANTITY;
        this.increment = isAndroid() ? ANDROID_INCREMENT : IOS_INCREMENT;
        this.decrement = isAndroid() ? ANDROID_DECREMENT : IOS_DECREMENT;
        this.addToCartButton = isAndroid() ? ANDROID_ADD_TO_CART : IOS_ADD_TO_CART;
        this.cartBadge = isAndroid() ? ANDROID_CART_BADGE : IOS_CART_BADGE;
    }

    public boolean isDisplayed() {
        return isVisible(productTitle);
    }

    public String getProductTitle() {
        return getText(productTitle);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public void selectBlueColor() {
        click(blueColor);
    }

    public boolean isBlueColorSelected() {
        if (!isAndroid()) {
            return driver.findElement(blueColor).isSelected();
        }
        if (!isVisible(blueColor) || !isVisible(selectedColorIndicator)) {
            return false;
        }

        var blueBounds = driver.findElement(blueColor).getRect();
        var selectedBounds = driver.findElement(selectedColorIndicator).getRect();
        return selectedBounds.getX() <= blueBounds.getX()
                && selectedBounds.getY() <= blueBounds.getY()
                && selectedBounds.getX() + selectedBounds.getWidth()
                >= blueBounds.getX() + blueBounds.getWidth()
                && selectedBounds.getY() + selectedBounds.getHeight()
                >= blueBounds.getY() + blueBounds.getHeight();
    }

    public String getQuantity() {
        return getText(quantity);
    }

    public void setQuantity(int desiredQuantity) {
        int currentQuantity = Integer.parseInt(getQuantity().trim());
        while (currentQuantity < desiredQuantity) {
            click(increment);
            currentQuantity++;
        }
        while (currentQuantity > desiredQuantity) {
            click(decrement);
            currentQuantity--;
        }
    }

    public void addToCart() {
        click(addToCartButton);
    }

    public String getCartBadgeText() {
        return getText(cartBadge);
    }
}
