package tryingPOM.tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import tryingPOM.pageObjects.CartPage;
import tryingPOM.pageObjects.LandingPage;
import tryingPOM.pageObjects.LoginPage;

public class TryingSortOptions{
	@Test
	public void tryingSorts() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://ecommerce.artoftesting.com/");
		driver.manage().window().maximize();
		LoginPage loginPage = new LoginPage(driver);
		LandingPage landingPage = loginPage.loginCreds("auth_user");
		String bookName = "To Kill a Mockingbird";
		landingPage.verifyLogin();
		landingPage.ClickMultipleTimes(landingPage.getIncrementBtn(), 3);
		landingPage.addToCart(bookName);
		CartPage cartPage = landingPage.CartClick();
		cartPage.verifybooks();	
		int count = Integer.parseInt(cartPage.getBookCount());
		cartPage.bookCancellation();
		int cartCount = Integer.parseInt(cartPage.getCartCount());
		Thread.sleep(1000);	
		System.out.println(cartCount);
		landingPage.headerbtn();
		Thread.sleep(1000);	
		landingPage.CartClick();
		cartPage.verifybooks();	
//		Assert.assertEquals(count, cartCount);
//		for(String book:selectedBooks)
//		{
//			Assert.assertTrue(cartPage.isBookPresent(book));
//			System.out.println("Verified in cart: "+book);
//		}
		
		
		
	}
}
