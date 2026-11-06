package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final By ANDROID_USERNAME = AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET");
    private static final By ANDROID_PASSWORD = AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordET");
    private static final By ANDROID_LOGIN_BUTTON = AppiumBy.id("com.saucelabs.mydemoapp.android:id/loginBtn");

    // iOS locators are based on the bundled app's UI and need simulator verification.
    private static final By IOS_USERNAME = AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[1]");
    private static final By IOS_PASSWORD = AppiumBy.iOSClassChain("**/XCUIElementTypeSecureTextField[1]");
    private static final By IOS_LOGIN_BUTTON = AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`label == \"Login\"`]");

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
        enterText(username, usernameValue);
        enterText(password, passwordValue);
        click(loginButton);
        return new ProductsPage(driver);
    }
}
