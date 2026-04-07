package Pages;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    By firstProduct = By.xpath("(//li[@class='product-base'])[1]");
    By sizeButton = By.xpath("(//p[@class='size-buttons-unified-size'])[1]");
    By addToBag = By.xpath("//div[contains(text(),'ADD TO BAG')]");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void selectProduct() {

        driver.findElement(firstProduct).click();

        // Switch to new tab
        Set<String> windows = driver.getWindowHandles();
        List<String> tabs = new ArrayList<>(windows);
        driver.switchTo().window(tabs.get(1));
    }

    public void addProductToCart() {

        // Select size
        wait.until(ExpectedConditions.elementToBeClickable(sizeButton)).click();

        // Click Add to Bag
        wait.until(ExpectedConditions.elementToBeClickable(addToBag)).click();
    }
}