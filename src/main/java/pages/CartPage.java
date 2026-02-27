package pages;

import com.microsoft.playwright.Page;

public class CartPage {
    private final Page page;
    private final String checkoutButton = "#checkout";

    public CartPage(Page page) {
        this.page = page;
    }

    public void checkout() {
        page.click(checkoutButton);
    }
}
