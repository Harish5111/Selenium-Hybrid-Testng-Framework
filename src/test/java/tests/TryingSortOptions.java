package tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CartPage;
import pageObjects.LandingPage;
import pageObjects.LoginPage;
import testComponents.BaseTest;

public class TryingSortOptions extends BaseTest{
	@Test
	public void tryingSorts() throws InterruptedException ///label this as a bug u found
	{
		LandingPage landingPage = loginPage.loginCreds("auth_user");
		String bookName = "To Kill a Mockingbird";
		landingPage.ClickMultipleTimes(landingPage.getIncrementBtn(), 3);
		landingPage.addToCart(bookName);
		CartPage cartPage = landingPage.CartClick();
		cartPage.verifybooks();	
		int count = Integer.parseInt(cartPage.getBookCount());
		System.out.println(count);
		cartPage.bookCancellation();
		int cartCount = Integer.parseInt(cartPage.getCartCount());
		Thread.sleep(1000);	
		System.out.println(cartCount);
		landingPage.headerbtn();
		Thread.sleep(1000);	
		landingPage.CartClick();
		cartPage.verifybooks();	
		//Assert.assertEquals(count, cartCount);
		/*Assert.assertEquals(count, cartCount);
		for(String book:selectedBooks)
		{
			Assert.assertTrue(cartPage.isBookPresent(book));
			System.out.println("Verified in cart: "+book);
		}*/	
	}
}
