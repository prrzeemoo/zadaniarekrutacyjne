package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private final By cartContainer = By.xpath("//h1[text()='Twój koszyk']");

    private final By cartItemPrice = By.xpath("//span[@data-qa='BKT_Activation']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitForVisible(cartContainer) != null;
    }

    public String getCartItemPrice() {
        return waitForVisible(cartItemPrice).getText().trim();
    }

    public boolean containsDevice(String deviceName) {
        By deviceInCart = By.xpath(
                String.format("//div[@data-qa='BKT_ItemTitle0']/h3[contains(text(),'%s')]", deviceName)
        );
        try {
            return waitForVisible(deviceInCart) != null;
        } catch (Exception e) {
            return false;
        }
    }
}