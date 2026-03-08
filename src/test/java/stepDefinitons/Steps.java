package stepDefinitons;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class Steps {
	WebDriver driver;

	@Given("the user is on the nopCommerce login page")
	public void the_user_is_on_the_nop_commerce_login_page() {
		driver = new EdgeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}

	@When("the user enters valid credentials \\(username: {string}, password: {string})")
	public void the_user_enters_valid_credentials_username_password(String username, String password) {
		driver.findElement(By.id("user-name")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
	}

	@When("the user clicks on the Login button")
	public void the_user_clicks_on_the_login_button() {
		driver.findElement(By.id("login-button")).click();

	}

	@Then("the user should be redirected to the Products page")
	public void the_user_should_be_redirected_to_the_my_account_page() {
	String actualResult = driver.findElement(By.xpath("(//span[@class='title'])[1]")).getText();
	Assert.assertEquals("Products", actualResult);
	}

	@Then("the user should see Swag Labs")
	public void the_user_should_see_a_swag_labs() {
	String actualResult = driver.findElement(By.xpath("(//div[@class='app_logo'])[1]")).getText();
	Assert.assertEquals("Swag Labs", actualResult);
	driver.quit();

	}

}
