import com.microsoft.playwright.*;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import pages.*;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.stream.Stream;

public class SauceDemoTest {

    @ParameterizedTest
    @MethodSource("getBrowsers")
    @Description("Flujo completo de compra en SauceDemo")
    void testPurchaseFlow(String browserName) {
        try (Playwright playwright = Playwright.create()) {
            boolean isHeadless = Boolean.parseBoolean(System.getProperty("headless", "true"));
            int slowMo = Integer.parseInt(System.getProperty("slowMo", "0"));

            BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                    .setHeadless(isHeadless)
                    .setSlowMo(slowMo)
                    .setArgs(Arrays.asList("--start-maximized"));

            Browser browser;
            if (browserName.equalsIgnoreCase("firefox")) {
                browser = playwright.firefox().launch(options);
            } else if (browserName.equalsIgnoreCase("edge")) {
                browser = playwright.chromium().launch(options.setChannel("msedge"));
            } else {
                browser = playwright.chromium().launch(options.setChannel("chrome"));
            }

            Browser.NewContextOptions contextOptions = new Browser.NewContextOptions()
                    .setViewportSize(null)
                    .setRecordVideoDir(Paths.get("target/videos/" + browserName));

            try (BrowserContext context = browser.newContext(contextOptions)) {
                Page page = context.newPage();
                
                // Capturar logs de la consola
                StringBuilder consoleLogs = new StringBuilder();
                page.onConsoleMessage(msg -> {
                    consoleLogs.append(String.format("[%s] %s\n", msg.type(), msg.text()));
                });

                try {
                    performPurchaseSteps(page, browserName);
                } finally {
                    // Adjuntar logs de consola al reporte
                    Allure.addAttachment("Console Logs - " + browserName, "text/plain", consoleLogs.toString());
                    
                    Path videoPath = page.video().path();
                    context.close(); // Cerramos el contexto para asegurar que el vídeo se guarde
                    
                    // Adjuntar el vídeo al reporte de Allure
                    attachVideo(videoPath, browserName);
                }

            } finally {
                browser.close();
            }
        }
    }

    private void attachVideo(Path videoPath, String browserName) {
        try (InputStream is = Files.newInputStream(videoPath)) {
            Allure.addAttachment("Video - " + browserName, "video/webm", is, ".webm");
        } catch (IOException e) {
            System.err.println("No se pudo adjuntar el vídeo: " + e.getMessage());
        }
    }

    static Stream<String> getBrowsers() {
        String browser = System.getProperty("browser");
        if (browser != null && !browser.isEmpty()) {
            return Stream.of(browser);
        }
        return Stream.of("chrome", "edge", "firefox");
    }

    private void performPurchaseSteps(Page page, String browserName) {
        LoginPage loginPage = new LoginPage(page);
        InventoryPage inventoryPage = new InventoryPage(page);
        CartPage cartPage = new CartPage(page);
        CheckoutPage checkoutPage = new CheckoutPage(page);
        CheckoutOverviewPage overviewPage = new CheckoutOverviewPage(page);

        navigateAndCapture(page, "https://www.saucedemo.com/", "Login Page", browserName);
        
        login(loginPage, "standard_user", "secret_sauce", browserName, page);
        
        addItemsToCart(inventoryPage, browserName, page);
        
        goToCartAndCheckout(inventoryPage, cartPage, browserName, page);

        fillCheckoutInfo(checkoutPage, "Andrés", "León", "123456", browserName, page);

        finishPurchase(overviewPage, browserName, page);
    }

    @Step("Navegar a {url}")
    private void navigateAndCapture(Page page, String url, String stepName, String browser) {
        page.navigate(url);
        saveScreenshot(page, browser, stepName);
    }

    @Step("Realizar login con usuario {username}")
    private void login(LoginPage loginPage, String username, String password, String browser, Page page) {
        loginPage.login(username, password);
        saveScreenshot(page, browser, "After Login");
    }

    @Step("Agregar elementos al carrito")
    private void addItemsToCart(InventoryPage inventoryPage, String browser, Page page) {
        inventoryPage.addToCart("Sauce Labs Backpack");
        inventoryPage.addToCart("Sauce Labs Bolt T-Shirt");
        inventoryPage.addToCart("Sauce Labs Bike Light");
        saveScreenshot(page, browser, "Items Added");
    }

    @Step("Ir al carrito y hacer Checkout")
    private void goToCartAndCheckout(InventoryPage inventoryPage, CartPage cartPage, String browser, Page page) {
        inventoryPage.goToCart();
        saveScreenshot(page, browser, "Cart Page");
        cartPage.checkout();
        saveScreenshot(page, browser, "Checkout Initial");
    }

    @Step("Llenar información de Checkout")
    private void fillCheckoutInfo(CheckoutPage checkoutPage, String firstName, String lastName, String zipCode, String browser, Page page) {
        checkoutPage.fillInformation(firstName, lastName, zipCode);
        saveScreenshot(page, browser, "Checkout Info Filled");
        checkoutPage.clickContinue();
        saveScreenshot(page, browser, "After Continue");
    }

    @Step("Finalizar compra en Overview")
    private void finishPurchase(CheckoutOverviewPage overviewPage, String browser, Page page) {
        saveScreenshot(page, browser, "Checkout Overview");
        overviewPage.clickFinish();
        saveScreenshot(page, browser, "Checkout Complete");
    }

    @Attachment(value = "{stepName} - {browser}", type = "image/png")
    private byte[] saveScreenshot(Page page, String browser, String stepName) {
        return page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("target/screenshots/" + browser + "/" + stepName + ".png")));
    }
}


