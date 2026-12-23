package org.zfd.spm.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CartPage {
    private final Page page;

    public CartPage(Page page) {
        this.page = page;
    }

    public boolean containsProduct(String productName) {
        Locator productRows = page.locator("#productCartTables tr")
                .filter(new Locator.FilterOptions().setHasText(productName));
        return productRows.count() > 0;
    }

    public void placeOrder() {
        page.getByText("Place Order", new Page.GetByTextOptions().setExact(true)).click();
    }
}
