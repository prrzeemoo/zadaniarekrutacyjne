package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private final By shopMenuLink = By.linkText("Sklep");
    private final By shoppingCartButton = By.xpath("//button[@aria-label='Koszyk']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open(String url) {
        driver.get(url);
        acceptCookiesIfPresent();
    }

    public boolean isLoaded() {
        return driver.getTitle().toLowerCase().contains("t-mobile");
    }

    public ShopPage hoverAndClickShop() {
        clickElement(shopMenuLink);
        return new ShopPage(driver);
    }

    public CartPage clickCart() {
        clickElement(shoppingCartButton);
        return new CartPage(driver);
    }
}