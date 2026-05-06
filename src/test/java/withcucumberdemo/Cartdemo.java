package withcucumberdemo;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import Hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Cartdemo {

    WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(15));
    SoftAssert sa = new SoftAssert();

    @Given("User is on Home page")
    public void user_is_on_home_page() {
        Hooks.driver.get("https://www.demoblaze.com/");
    }

    @When("User clicks the {string} product")
    public void user_clicks_the_product(String productName) {

        WebElement product = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='" + productName + "']")));
        product.click();
    }

    @Then("User should able to view add to cart button")
    public void user_should_able_to_view_add_to_cart_button() {

        WebElement addToCart = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[normalize-space()='Add to cart']")));

        sa.assertEquals(addToCart.getText(), "Add to cart");
    }

    @When("User clicks add to cart it should shows popup message like product added")
    public void user_clicks_add_to_cart_it_should_shows_popup_message_like_product_added() {

        Hooks.driver.findElement(By.xpath("//a[normalize-space()='Add to cart']")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = Hooks.driver.switchTo().alert();

        String alertText = alert.getText();
        sa.assertTrue(alertText.contains("Product added"));

        alert.accept();
    }

    @Then("the {string} should be visible in the cart with price")
    public void the_should_be_visible_in_the_cart_with_price(String productName) {

       Hooks.driver.findElement(By.id("cartur")).click();

        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//td[normalize-space()='" + productName + "']")));

        sa.assertEquals(product.getText(), productName);
        WebElement price = Hooks.driver.findElement(
                By.xpath("//td[normalize-space()='" + productName + "']/following-sibling::td"));

        System.out.println("Product Price: " + price.getText());

        sa.assertAll();
    }
}