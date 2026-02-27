package pages;

import com.microsoft.playwright.Page;

public class CheckoutOverviewPage {
    private final Page page;
    private final String finishButton = "#finish";

    public CheckoutOverviewPage(Page page) {
        this.page = page;
    }

    public void clickFinish() {
        page.click(finishButton);
    }
}
