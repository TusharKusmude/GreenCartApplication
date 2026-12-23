package org.zfd.spm.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class HomePage {
    private static final String BASE_URL = System.getProperty(
            "greencart.baseUrl",
            "https://rahulshettyacademy.com/seleniumPractise/#/"
    );

    private final Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    public HomePage navigate() {
        page.navigate(BASE_URL);
        page.locator(".products").waitFor();
        return this;
    }

    public HomePage searchFor(String productName) {
        page.locator("input.search-keyword").fill(productName);
        return this;
    }

    public HomePage addProductToCart(String productName) {
        Locator product = page.locator(".product")
                .filter(new Locator.FilterOptions().setHasText(productName));
        product.locator("button").filter(
                new Locator.FilterOptions().setHasText("ADD TO CART")
        ).click();
        return this;
    }

    public HomePage openCartPreview() {
        page.locator(".cart-icon").click();
        page.locator(".cart-preview")
                .waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return this;
    }

    public boolean cartPreviewContains(String productName) {
        return page.locator(".cart-preview").getByText(productName).isVisible();
    }

    public CartPage proceedToCheckout() {
        page.locator(".cart-preview")
                .getByText("PROCEED TO CHECKOUT")
                .click();
        page.locator("#productCartTables").waitFor(
                new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE)
        );
        return new CartPage(page);
    }
}
