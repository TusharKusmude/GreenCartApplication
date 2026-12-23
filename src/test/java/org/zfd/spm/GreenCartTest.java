package org.zfd.spm;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.zfd.spm.pages.CartPage;
import org.zfd.spm.pages.HomePage;

public class GreenCartTest extends BaseTest {
    @Test
    public void canSearchAndAddProductToCart() {
        HomePage homePage = new HomePage(page)
                .navigate()
                .searchFor("Cucumber")
                .addProductToCart("Cucumber")
                .openCartPreview();

        Assert.assertTrue(homePage.cartPreviewContains("Cucumber"));

        CartPage cartPage = homePage.proceedToCheckout();
        Assert.assertTrue(cartPage.containsProduct("Cucumber"));
    }
}
