package tests;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.CartPage;
import pageObjects.ConfirmationPage;
import pageObjects.LandingPage;
import pageObjects.TestingConstants;
import testComponents.BaseTest;

public class ProductValidations extends BaseTest{
		
	@Test
	public void verifyProducts() //adding products to cart and using assertion
	{		
		landingPage = loginPage.loginCreds("auth_user");
		//landingPage.verifyLogin();
		landingPage.findBooks();
		for(String book:TestingConstants.books)
		{
			landingPage.getProductName(book);
			landingPage.addToCart(book);
		}
		CartPage cartPage = landingPage.CartClick();		
		cartPage.verifybooks();			
		
		for(String book:TestingConstants.books) 
		{
			Assert.assertTrue(cartPage.isBookPresent(book),"Book found in the cart" + book);
			System.out.println("Books added are " + book);
		}		
		ConfirmationPage cnfrmPage = cartPage.CheckOutButton();
		String crctmsg = cnfrmPage.getConfirmationMessage();
		Assert.assertEquals(crctmsg, "Thank you For Shopping With Us");
		System.out.println(crctmsg);
	}
	
	@Test(groups= {"verifying"})
	public void verifySorting() //clicking on sort and adding books to cart and using assertion to verify the books
	{
		LandingPage landingPage = loginPage.loginCreds("auth_user");
		//landingPage.verifyLogin();
		landingPage.clickSort2();
		List<String> selectedBooks = new ArrayList<>();
		List<WebElement> books = landingPage.getProductTitles();
		for(int i=0;i<2&&i<books.size() ;i++)
		{
			String name = books.get(i).getText();
			selectedBooks.add(name);
			landingPage.addToCart(name);
		}
		CartPage cartPage = landingPage.CartClick();
		cartPage.verifybooks();
		for(String book:selectedBooks)
		{
			Assert.assertTrue(cartPage.isBookPresent(book));
			System.out.println("Verified in cart: "+book);
		}
	}
	
	@Test(groups= {"verifying"})
	public void sortJumping() throws InterruptedException //using sort for 2 times and adding books to the cart
	{
		LandingPage landingPage = loginPage.loginCreds("auth_user");
		//landingPage.verifyLogin();
		landingPage.clickSort3();
		List<String> selectedBooks = new ArrayList<>();
		List<WebElement> books = landingPage.getProductTitles();
		for(int i=0;i<2&&i<books.size() ;i++)
		{
			String name = books.get(i).getText();
			selectedBooks.add(name);
			landingPage.addToCart(name);
		}
		CartPage cartPage = landingPage.CartClick();
		landingPage.headerbtn();
		landingPage.clickSort4();
		for(int i=0;i<2&&i<books.size() ;i++)
		{
			String name = books.get(i).getText();
			selectedBooks.add(name);
			landingPage.addToCart(name);
		}
		cartPage = landingPage.CartClick();
	}
	
	@Test(groups= {"bug"})
	public void cartCount() throws InterruptedException //cart count inconsistent bug
	{
		String bookName = "To Kill a Mockingbird";
		LandingPage landingPage = loginPage.loginCreds("auth_user");
		//landingPage.verifyLogin();
		landingPage.ClickMultipleTimes(landingPage.getIncrementBtn(), 3);
		landingPage.addToCart(bookName);
		CartPage cartPage = landingPage.CartClick();
		cartPage.verifybooks();	
		cartPage.bookCancellation();
		/*int cartCount = Integer.parseInt(cartPage.getCartCount());
		Thread.sleep(1000);	
		System.out.println(cartCount);*/
		cartPage.verifybooks();
	}
}

