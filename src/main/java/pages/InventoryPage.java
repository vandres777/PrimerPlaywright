package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class InventoryPage {
    private final Page page;
    private final String cartIcon = ".shopping_cart_link";

    public InventoryPage(Page page) {
        this.page = page;
    }

    public void addToCart(String itemName) {
        // Asegurar que el contenedor de productos sea visible antes de interactuar
        page.waitForSelector(".inventory_list");
        page.locator("div.inventory_item")
                .filter(new Locator.FilterOptions().setHasText(itemName))
                .locator("button")
                .click();
    }

    public void goToCart() {
        page.click(cartIcon);
    }
}
