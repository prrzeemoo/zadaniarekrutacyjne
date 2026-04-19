package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import pages.ShopPage;

import static org.junit.Assert.*;

public class ShopSteps {

    private WebDriver driver;
    private HomePage homePage;
    private ShopPage shopPage;
    private ProductPage productPage;
    private CartPage cartPage;
    private String rememberedPrice;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && driver instanceof TakesScreenshot ts) {
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Błąd: " + scenario.getName());
        }
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("Otwieram przegladarke i przechodze na strone {string}")
    public void openBrowser(String url) {
        homePage = new HomePage(driver);
        homePage.open(url);
        assertTrue("Strona główna T-Mobile nie jest widoczna", homePage.isLoaded());
    }

    @When("Z gornej belki wybieram {string}")
    public void clickTopMenuShop(String menuItem) {
        shopPage = homePage.hoverAndClickShop();
    }

    @And("Klikam {string} z sekcji {string}")
    public void clickBezAbonamentu(String linkText, String section) {
        shopPage.clickBezAbonamentu();
        assertTrue("Lista smartfonów nie jest widoczna", shopPage.isSmartphoneListVisible());
    }

    @And("Klikam na urzadzenie o nazwie {string}")
    public void selectDevice(String deviceName) {
        productPage = shopPage.selectDeviceByName(deviceName);
        assertTrue("Strona produktu nie załadowała się", productPage.isLoaded());
    }

    @And("Zapamietuje cene produktu")
    public void rememberPrice() {
        rememberedPrice = productPage.getProductPrice();
        assertNotNull("Cena produktu jest null", rememberedPrice);
    }

    @And("Klikam {string}")
    public void clickButton(String buttonText) {
        cartPage = productPage.clickAddToCart();
    }

    @Then("Widoczna jest strona koszyka")
    public void verifyCartPageVisible() {
        assertTrue("Strona koszyka nie jest widoczna", cartPage.isLoaded());
    }

    @And("Cena urzadzenia w koszyku zgadza sie z cena ze strony produktu")
    public void verifyPriceInCart() {
        String cartPrice = cartPage.getCartItemPrice();
        assertEquals("Cena w koszyku różni się od ceny produktu!", rememberedPrice, cartPrice);
    }

    @When("Przechodze na strone glowna T-Mobile")
    public void goToHomePage() {
        driver.navigate().to("https://www.t-mobile.pl");
        homePage = new HomePage(driver);
        assertTrue("Strona główna T-Mobile nie jest widoczna", homePage.isLoaded());
    }

    @And("Klikam w {string}")
    public void clickShoppingCartButton(String buttonText) {
        cartPage = homePage.clickCart();
    }

    @Then("Koszyk zawiera urzadzenie {string}")
    public void verifyCartContainsDevice(String deviceName) {
        assertTrue("Koszyk nie zawiera urządzenia: " + deviceName, cartPage.containsDevice(deviceName));
    }
}