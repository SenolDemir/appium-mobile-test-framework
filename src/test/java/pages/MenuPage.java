package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MenuPage extends BasePage {

    private static final By ANDROID_MENU_BUTTON = AppiumBy.accessibilityId("View menu");
    private static final By ANDROID_LOGIN = AppiumBy.accessibilityId("Login Menu Item");
    private static final By ANDROID_LOGOUT = AppiumBy.accessibilityId("Logout Menu Item");
    private static final By ANDROID_CONFIRM_LOGOUT = AppiumBy.id("android:id/button1");
    private static final By ANDROID_CATALOG = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/itemTV\").text(\"Catalog\")");

    private static final By IOS_MENU_BUTTON = AppiumBy.accessibilityId("More-tab-item");
    private static final By IOS_LOGIN = AppiumBy.accessibilityId("Login Button");
    private static final By IOS_LOGOUT = AppiumBy.accessibilityId("LogOut-menu-item");
    private static final By IOS_CATALOG = AppiumBy.accessibilityId("Catalog-tab-item");

    private final By menuButton;
    private final By login;
    private final By logout;
    private final By catalog;

    public MenuPage(AppiumDriver driver) {
        super(driver);
        this.menuButton = isAndroid() ? ANDROID_MENU_BUTTON : IOS_MENU_BUTTON;
        this.login = isAndroid() ? ANDROID_LOGIN : IOS_LOGIN;
        this.logout = isAndroid() ? ANDROID_LOGOUT : IOS_LOGOUT;
        this.catalog = isAndroid() ? ANDROID_CATALOG : IOS_CATALOG;
    }

    public MenuPage open() {
        if (!isMenuOpen()) {
            click(menuButton);
        }
        return this;
    }

    public boolean isDisplayed() {
        return wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(login),
                ExpectedConditions.visibilityOfElementLocated(logout)));
    }

    private boolean isMenuOpen() {
        return driver.findElements(login).stream().anyMatch(element -> element.isDisplayed())
                || driver.findElements(logout).stream().anyMatch(element -> element.isDisplayed());
    }

    public boolean isLoginDisplayed() {
        return isVisible(login);
    }

    public boolean isLogoutDisplayed() {
        return isVisible(logout);
    }

    public boolean isLoggedIn() {
        isDisplayed();
        return driver.findElements(logout).stream().anyMatch(element -> element.isDisplayed());
    }

    public LoginPage openLogin() {
        click(login);
        return new LoginPage(driver);
    }

    public LoginPage logout() {
        click(logout);
        if (isAndroid()) {
            click(ANDROID_CONFIRM_LOGOUT);
        }
        return new LoginPage(driver);
    }

    public ProductsPage openCatalog() {
        click(catalog);
        return new ProductsPage(driver);
    }
}
