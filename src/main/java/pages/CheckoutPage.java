package pages;

import com.microsoft.playwright.Page;

public class CheckoutPage {
    private final Page page;
    private final String firstNameInput = "#first-name";
    private final String lastNameInput = "#last-name";
    private final String postalCodeInput = "#postal-code";
    private final String continueButton = "#continue";

    public CheckoutPage(Page page) {
        this.page = page;
    }

    public void fillInformation(String firstName, String lastName, String postalCode) {
        page.fill(firstNameInput, firstName);
        page.fill(lastNameInput, lastName);
        page.fill(postalCodeInput, postalCode);
    }

    public void clickContinue() {
        page.click(continueButton);
    }
}
