package tryingPOM;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import tryingPOM.pageObjects.CartPage;
import tryingPOM.pageObjects.LandingPage;
import tryingPOM.pageObjects.LoginPage;
import tryingPOM.pageObjects.TestingConstants;

public class ApplyingPOM{	
	
	@Test	
	public void applyingPOM () throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
//		driver.get("https://ecommerce.artoftesting.com/");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));			
		LoginPage loginPage = new LoginPage(driver);
		LandingPage landingPage = loginPage.loginCreds("auth_user");			
		landingPage.findBooks();		
		landingPage.getProductName(TestingConstants.bookName1);
		landingPage.addToCart(TestingConstants.bookName1);				
		landingPage.getProductName(TestingConstants.bookName2);
		landingPage.addToCart(TestingConstants.bookName2);				
		landingPage.getProductName(TestingConstants.bookName3);
		landingPage.addToCart(TestingConstants.bookName3);		
		CartPage cartPage = landingPage.CartClick();		
		cartPage.verifybooks();				
		Assert.assertTrue(cartPage.isBookPresent(TestingConstants.bookName1));
		Assert.assertTrue(cartPage.isBookPresent(TestingConstants.bookName2));
		Assert.assertTrue(cartPage.isBookPresent(TestingConstants.bookName3));		
		cartPage.CheckOutButton();
		driver.close();
	}
}
