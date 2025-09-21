package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchResultsPage;

public class FlipkartTest extends BaseTest{

	@Test
    public void testAddToCartFlow() {
        HomePage home = new HomePage(driver);
        home.closeLoginPopup();
        home.searchProduct("iPhone 16 Pro Max");

        SearchResultsPage searchResults = new SearchResultsPage(driver);
        searchResults.clickFirstProduct();

        String mainWindow = driver.getWindowHandle();

        ProductPage product = new ProductPage(driver);
        product.switchToProductTab(mainWindow);
        product.printProductDetails();
        
        product.clickAddToCart();

        try {
            Thread.sleep(3000); // small pause to let cart load, replace with explicit wait later
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.isCartDisplayed(), "❌ Cart is not displayed after adding product!");
    }
}
