package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private final Page page;
    private final String usernameInput = "#user-name";
    private final String passwordInput = "#password";
    private final String loginButton = "#login-button";

    public LoginPage(Page page) {
        this.page = page;
    }

    public void login(String username, String password) {
        page.fill(usernameInput, username);
        page.fill(passwordInput, password);
        page.click(loginButton);
        // Esperar a que la página de inventario cargue correctamente
        page.waitForSelector(".shopping_cart_link");
    }
}
