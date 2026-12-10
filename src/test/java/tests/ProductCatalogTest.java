package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductDetailsPage;
import pages.ProductsPage;
import utils.ExtentTestManager;

public class ProductCatalogTest extends BaseTest {


    @Test(
            groups = {"smoke", "regression"},
            description = "Open first product from catalog"
    )
    public void openFirstProductDetails() {

        ProductsPage products = new ProductsPage(driver);
        Assert.assertTrue(products.isDisplayed(), "Products page not displayed");

        // Read the title BEFORE leaving the catalog screen
        String catalogTitle = products.getFirstProductTitle();

        ProductDetailsPage details = products.openFirstProduct();
        Assert.assertTrue(details.isDisplayed(), "Product details page not displayed");

        Assert.assertEquals(details.getProductTitle(), catalogTitle,
                "Product title differs between catalog and details");

    }



}
