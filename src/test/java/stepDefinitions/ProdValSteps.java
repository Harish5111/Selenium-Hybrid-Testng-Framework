package stepDefinitions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CartPage;
import pageObjects.ConfirmationPage;
import pageObjects.LandingPage;
import pageObjects.LoginPage;
import pageObjects.TestingConstants;
import testComponents.BaseTest;

public class ProdValSteps extends BaseTest {
	
	List<String> selectedBooks = new ArrayList<>();
	String bookName = "To Kill a Mockingbird";

	/*@Given("I launch the application")
	public void I_launch_the_application() throws IOException
	{
		loginPage = launchApplication();
	}*/
	
	@Given("Log in with {string}")
	public void log_in_with_username(String userName) throws IOException
	{	
		loginPage = launchApplication();
		landingPage = loginPage.loginCreds(userName);
		//landingPage.verifyLogin();
	}
	
	@And("Find the books")
	public void Find_the_books()
	{
		landingPage.findBooks();
	}
	
	@And("Add books to the cart")
	public void Find_and_add_books_to_the_cart()
	{
		for(String book:TestingConstants.books)
		{
			landingPage.getProductName(book);
			landingPage.addToCart(book);
		}
	}
	
	@When("Checkout Page")
	public void Checkout_Page()
	{
		cartPage = landingPage.CartClick();
		cartPage.verifybooks();
	}
	
	@And("Verify the books")
	public void Verify_the_books()
	{	
		for(String book:TestingConstants.books) 
		{
			Assert.assertTrue(cartPage.isBookPresent(book),"Book found in the cart" + book);
			System.out.println("Books added are " + book);
		}		
	}
	
	@Then("Clicking on Checkout and {string} message is displayed.")
	public void Confirmation_message(String expectedMessage)
	{
		cnfrmPage = cartPage.CheckOutButton();
		String crctmsg = cnfrmPage.getConfirmationMessage();
		Assert.assertEquals(crctmsg, expectedMessage);
		System.out.println(crctmsg);
	}
	
	@And("Click the sort button")
	public void Click_the_sort_button()
	{
		landingPage.clickSort2();
	}
	
	@And("Select and add books to the cart")
	public void Select_and_added_books_to_the_cart()
	{
		//List<String> selectedBooks = new ArrayList<>();
		List<WebElement> books = landingPage.getProductTitles();
		for(int i=0;i<2&&i<books.size() ;i++)
		{
			String name = books.get(i).getText();
			selectedBooks.add(name);
			landingPage.addToCart(name);
		}
	}
	
	@And("Verify the books in cart")
	public void Verify_the_books_in_cart()
	{
		for(String book:selectedBooks)
		{
			Assert.assertTrue(cartPage.isBookPresent(book));
			System.out.println("Verified in cart: "+book);
		}
	}
	
	@And("Click third sort button")
	public void Click_third_sort_button()
	{
		landingPage.clickSort3();
	}
	
	@And("Click fourth sort button")
	public void Click_fourth_sort_button()
	{
		landingPage.clickSort4();
	}
	
	@And("Click header button")
	public void Click_header_button() throws InterruptedException
	{
		Thread.sleep(2000);
		landingPage.headerbtn();
	}
	
	@And("Click the increase button multiple times")
	public void Click_the_increase_button_multiple_times()
	{
		landingPage.ClickMultipleTimes(landingPage.getIncrementBtn(), 3);
		landingPage.addToCart(bookName);
	}
	
	@And("Delete the books")
	public void Delete_the_books()
	{
		cartPage.bookCancellation();
	}
}