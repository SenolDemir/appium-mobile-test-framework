package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final By ANDROID_USERNAME = AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET");
    private static final By ANDROID_PASSWORD = AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordET");
    private static final By ANDROID_LOGIN_BUTTON = AppiumBy.id("com.saucelabs.mydemoapp.android:id/loginBtn");

    private static final By IOS_USERNAME = AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[1]");
    private static final By IOS_PASSWORD = AppiumBy.iOSClassChain("**/XCUIElementTypeSecureTextField[1]");
    private static final By IOS_LOGIN_BUTTON = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`label == \"Login\"`]");
    private static final By IOS_SHIPPING_HEADING = AppiumBy.accessibilityId("Enter a shipping address");

    private final By username;
    private final By password;
    private final By loginButton;

    public LoginPage(AppiumDriver driver) {
        super(driver);
        this.username = isAndroid() ? ANDROID_USERNAME : IOS_USERNAME;
        this.password = isAndroid() ? ANDROID_PASSWORD : IOS_PASSWORD;
        this.loginButton = isAndroid() ? ANDROID_LOGIN_BUTTON : IOS_LOGIN_BUTTON;
    }

    public boolean isDisplayed() {
        return isVisible(username) && isVisible(password) && isVisible(loginButton);
    }

    public ProductsPage login(String usernameValue, String passwordValue) {
        submitCredentials(usernameValue, passwordValue);
        return new ProductsPage(driver);
    }

    public ShippingAddressPage loginForCheckout(String usernameValue, String passwordValue) {
        submitCredentials(usernameValue, passwordValue);
        if (!isAndroid()) {
            dismissIosSavePasswordPromptIfPresent(IOS_SHIPPING_HEADING);
        }
        return new ShippingAddressPage(driver);
    }

    private void submitCredentials(String usernameValue, String passwordValue) {
        enterText(username, usernameValue);
        enterText(password, passwordValue);
        if (!isAndroid()) {
            driver.executeScript("mobile: hideKeyboard");
        }
        click(loginButton);
    }
}
