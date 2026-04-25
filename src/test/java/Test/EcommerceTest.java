package Test;

import Base.BaseTest;
import org.testng.annotations.Test;
import Pages.*;

public class EcommerceTest extends BaseTest {

    @Test
    public void testFlow() {

        HomePage home = new HomePage(driver);
        home.search("Laptop");

        SearchResultPage search = new SearchResultPage(driver);
        search.clickFirstProduct();

        ProductPage product = new ProductPage(driver);
        product.switchTab();
        product.addProductToCart();

        CartPage cart = new CartPage(driver);
        cart.verifyCart();
    }
}