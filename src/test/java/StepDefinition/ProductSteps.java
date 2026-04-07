package StepDefinition;

import org.testng.Assert;
import Base.BaseTest;
import io.cucumber.java.en.*;
import Pages.CartPage;
import Pages.HomePage;
import Pages.ProductPage;

public class ProductSteps extends BaseTest {

    HomePage home;
    ProductPage product;
    CartPage cart;

    int unitPrice;
    int totalPrice;
    int quantity = 10;

    @Given("User is on the Myntra homepage")
    public void user_is_on_homepage() {
        home = new HomePage(driver);
    }

    @When("User searches for {string}")
    public void user_searches_product(String item) {
        home.searchProduct(item);
    }

    @And("User selects a product from results")
    public void user_selects_product() {
        product = new ProductPage(driver);
        product.selectProduct();
    }

    @And("User adds product to cart")
    public void add_product_to_cart() {
        product.addProductToCart();
    }

    @And("User navigates to cart page")
    public void go_to_cart() {
        cart = new CartPage(driver);
        cart.goToCart();   // IMPORTANT
    }

    @And("User updates quantity to 10")
    public void update_quantity() {
        cart.updateQuantity();
    }

    @Then("Total price should equal unit price multiplied by quantity")
    public void verify_price() {

        int unitPrice = cart.getUnitPrice();
        int totalPrice = cart.getTotalPrice();

        int expectedPrice = unitPrice * 10;

        System.out.println("Unit Price : " + unitPrice);
        System.out.println("Expected Total : " + expectedPrice);
        System.out.println("Actual Total : " + totalPrice);

        Assert.assertEquals(totalPrice, expectedPrice, "Price calculation mismatch");
    }
}