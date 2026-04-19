package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    private final By addToCartButton = By.xpath("(//button[contains(@data-qa,'AddToBasket')]/span/div" +
            "[text()='Dodaj do koszyka'])[2]");

    private final By productPrice = By.xpath("//h2[text()='Cena urządzenia:']/following::span" +
            "[contains(.,'zł')][1]");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitForVisible(addToCartButton) != null;
    }

    public String getProductPrice() {
        return waitForVisible(productPrice).getText().trim();
    }

    public CartPage clickAddToCart() {
        clickElement(addToCartButton);
        return new CartPage(driver);
    }
}