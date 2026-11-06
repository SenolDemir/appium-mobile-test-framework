package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.MenuPage;
import pages.ProductsPage;
import utils.ConfigReader;

public class LoginLogoutTest extends BaseTest {

    @Test
    public void loginAndLogout() {
        String username = ConfigReader.get("login.username");
        String password = ConfigReader.get("login.password");
        Assert.assertFalse(username.isBlank(), "Login username must not be blank");
        Assert.assertFalse(password.isBlank(), "Login password must not be blank");

        MenuPage menu = new MenuPage(driver).open();
        Assert.assertTrue(menu.isDisplayed(), "Menu not displayed");
        if (menu.isLoggedIn()) {
            LoginPage loggedOut = menu.logout();
            Assert.assertTrue(loggedOut.isDisplayed(), "Login page not displayed after initial logout");
            menu.open();
        }

        Assert.assertTrue(menu.isLoginDisplayed(), "Login menu item not displayed");
        LoginPage login = menu.openLogin();
        Assert.assertTrue(login.isDisplayed(), "Login page not displayed");

        ProductsPage products = login.login(username, password);
        Assert.assertTrue(products.isDisplayed(), "Products page not displayed after login");
        menu.open();
        Assert.assertTrue(menu.isLogoutDisplayed(), "Logout menu item not displayed after login");

        LoginPage loggedOut = menu.logout();
        Assert.assertTrue(loggedOut.isDisplayed(), "Login page not displayed after logout");
        menu.open();
        Assert.assertTrue(menu.isLoginDisplayed(), "Login menu item not displayed after logout");
        Assert.assertTrue(menu.openCatalog().isDisplayed(), "Products page not displayed after logout");
    }
}
