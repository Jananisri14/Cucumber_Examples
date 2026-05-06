package withcucumberdemo;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login {

    WebDriver driver;
    WebDriverWait wait;
    SoftAssert sa = new SoftAssert();

    @When("User clicks Login Link")
    public void user_clicks_login_link() {
        driver.get("https://www.demoblaze.com/");
        wait.until(ExpectedConditions.elementToBeClickable(By.id("login2"))).click();
    }

    @When("User enters username as {string}")
    public void user_enters_username_as(String usernamestr) {
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
        username.sendKeys(usernamestr);
    }

    @When("User should enters password as {string}")
    public void user_should_enters_password_as(String passwordstr) {
        WebElement password = driver.findElement(By.id("loginpassword"));
        password.sendKeys(passwordstr);
        driver.findElement(By.xpath("//button[text()='Log in']")).click();
    }

    @Then("User should able to view Welcome username")
    public void user_should_able_to_view_welcome_username() {

        WebElement welcome = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));

        String actual = welcome.getText();
        String expected = "Welcome 2k22aids14@kiot.ac.in";

        sa.assertEquals(actual, expected);
        sa.assertAll();
    }
 
}