package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductDetailsPage;
import pages.ProductsPage;

public class ProductCatalogTest extends BaseTest {


    @Test
    public void openProductDetails() {

        ProductsPage products = new ProductsPage(driver);
        Assert.assertTrue(products.isDisplayed(), "Products page not displayed");

        ProductDetailsPage details = products.openFirstProduct();
        Assert.assertTrue(details.isDisplayed(), "Product details page not displayed");
        System.out.println("Opened product: " + details.getProductTitle());

    }

}
