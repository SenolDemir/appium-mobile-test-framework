package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductDetailsPage;
import pages.ProductsPage;

public class AddToCartTest extends BaseTest {

    @Test(
            groups = {"regression"},
            description = "Add first product to cart with blue color"
    )
    public void addFirstProductToCartWithBlueColor() {
        ProductsPage products = new ProductsPage(driver);
        Assert.assertTrue(products.isDisplayed(), "Products page not displayed");
        String catalogTitle = products.getFirstProductTitle();

        ProductDetailsPage details = products.openFirstProduct();
        Assert.assertTrue(details.isDisplayed(), "Product details page not displayed");
        Assert.assertEquals(details.getProductTitle(), catalogTitle,
                "Product title differs between catalog and details");

        details.selectBlueColor();
        Assert.assertTrue(details.isBlueColorSelected(), "Blue color should be selected");

        details.addToCart();
        Assert.assertEquals(details.getCartBadgeText().trim(), "1",
                "Cart badge should show one item after adding the product");
    }
}
