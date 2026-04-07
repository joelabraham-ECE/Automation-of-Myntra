package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    By bagIcon = By.xpath("//span[contains(text(),'Bag')]");

    By quantityDropdown = By.xpath("//div[contains(@class,'itemComponents-base-quantity')]");

    By quantity10 = By.xpath("//div[text()='10']");

    By doneButton = By.xpath("//button[@class='css-cilza6']");

    By unitPrice = By.xpath("(//span[contains(@class,'itemComponents-base-price')])[1]");

    By totalPrice = By.xpath("(//div[contains(@class,'priceDetail-base-row')]//span)[2]");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Navigate to Cart
    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(bagIcon)).click();
    }

    // Update quantity to 10
    public void updateQuantity() {

        wait.until(ExpectedConditions.elementToBeClickable(quantityDropdown)).click();

        WebElement qty10 = wait.until(ExpectedConditions.visibilityOfElementLocated(quantity10));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", qty10);

        wait.until(ExpectedConditions.elementToBeClickable(doneButton)).click();

        // Wait for cart price to refresh
        wait.until(ExpectedConditions.textToBePresentInElementLocated(totalPrice, "₹"));
    }

    // Get Unit Price
    public int getUnitPrice() {

        String priceText = driver.findElement(unitPrice).getText();

        priceText = priceText.replace("₹", "").replace(",", "").trim();

        return Integer.parseInt(priceText);
    }

    // Get Total Price
    public int getTotalPrice() {

        String totalText = driver.findElement(totalPrice).getText();

        totalText = totalText.replace("₹", "").replace(",", "").trim();

        return Integer.parseInt(totalText);
    }
}