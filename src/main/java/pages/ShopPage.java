package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;

public class ShopPage extends BasePage {

    private final By smartphoneWithoutContract = By.xpath("//a[contains(text(),'Bez abonamentu') " +
            "and ancestor::*[contains(.,'Smartfony')]]");

    public ShopPage(WebDriver driver) {
        super(driver);
    }

    public void clickBezAbonamentu() {
        waitForElement(smartphoneWithoutContract).click();
    }

    public boolean isSmartphoneListVisible() {
        return waitForVisible(By.cssSelector("[data-qa*='LST_ProductCard']")) != null;
    }

    public ProductPage selectDeviceByName(String deviceName) {
        By deviceLocator = By.xpath(String.format("//a[contains(@aria-label,'%s') and contains(@href, \"/telefony/\")]",
                deviceName));
        WebElement webElement = driver.findElement(deviceLocator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", webElement);
        waitForElement(deviceLocator).click();
        return new ProductPage(driver);
    }
}