package tests.android;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductDetailsPage;
import pages.ProductsPage;
import tests.BaseTest;
import java.time.Duration;

public class AndroidTest extends BaseTest {


    @Test
    public void test1() {
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//
//        System.out.println("App launched successfully!");
//
//        String FIRST_PRODUCT_IMAGE = "new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/productIV\").instance(0)";
//
//        WebElement firstProductImage = driver.
//                findElement(AppiumBy.androidUIAutomator(FIRST_PRODUCT_IMAGE));
//        firstProductImage.click();

        ProductsPage products = new ProductsPage(driver);
        Assert.assertTrue(products.isDisplayed(), "Products page not displayed");

        ProductDetailsPage details = products.openFirstProduct();
        Assert.assertTrue(details.isDisplayed(), "Product details page not displayed");
        System.out.println("Opened product: " + details.getProductTitle());


    }


}
