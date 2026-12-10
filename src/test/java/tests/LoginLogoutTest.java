package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.MenuPage;
import pages.ProductsPage;
import utils.ConfigReader;

public class LoginLogoutTest extends BaseTest {

    @Test(
            groups = {"smoke", "regression"},
            description = "Login with valid credentials"
    )
    public void login() {
        String username = ConfigReader.get("login.username");
        String password = ConfigReader.get("login.password");

        // Open the menu and check if the user is already logged in
        MenuPage menu = new MenuPage(driver).open();
        Assert.assertTrue(menu.isDisplayed(), "Menu not displayed");

        if (menu.isLoggedIn()) {
            LoginPage loggedOut = menu.logout();
            Assert.assertTrue(loggedOut.isDisplayed(), "Login page not displayed after initial logout");
            menu.open();
        }

        // open the login page
        Assert.assertTrue(menu.isLoginDisplayed(), "Login menu item not displayed");
        LoginPage login = menu.openLogin();
        Assert.assertTrue(login.isDisplayed(), "Login page not displayed");

        // perform login
        ProductsPage products = login.login(username, password);
        Assert.assertTrue(products.isDisplayed(), "Products page not displayed after login");
        menu.open();
        Assert.assertTrue(menu.isLogoutDisplayed(), "Logout menu item not displayed after login");
    }

    @Test(
            groups = {"regression"},
            dependsOnMethods = "login",
            description = "Logout with valid credentials"
    )
    public void logout() {

        // open the menu
        MenuPage menu = new MenuPage(driver).open();
        Assert.assertTrue(menu.isLogoutDisplayed(), "Logout menu item not displayed before logout");

        // perform logout
        LoginPage loggedOut = menu.logout();
        Assert.assertTrue(loggedOut.isDisplayed(), "Login page not displayed after logout");
        menu.open();
        Assert.assertTrue(menu.isLoginDisplayed(), "Login menu item not displayed after logout");
        Assert.assertTrue(menu.openCatalog().isDisplayed(), "Products page not displayed after logout");
    }
}
