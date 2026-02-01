package stepDefinitions;
import java.io.IOException;

import org.testng.Assert;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjects.CartPage;
import pageObjects.ConfirmationPage;
import pageObjects.LandingPage;
import pageObjects.LoginPage;
import testComponents.BaseTest;

public class ErrorValSteps extends BaseTest {
	
	@When("Verify the creds")
	public void Verify_the_creds()
	{
		Assert.assertEquals("Invalid username or password!", loginPage.getErrorMessage());
	}
	
	@When("Verify the login")
	public void Verify_the_login()
	{
		Assert.assertTrue(landingPage.verifyLogin());
	}
	
	@And("Add {string} to the cart")
	public void Add_prods_to_the_cart(String bookName)
	{
		landingPage.getProductName(bookName);
		landingPage.addToCart(bookName);
	}
}
