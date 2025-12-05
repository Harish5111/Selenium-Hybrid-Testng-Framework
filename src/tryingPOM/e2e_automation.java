package tryingPOM;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import tryingPOM.pageObjects.CartPage;
import tryingPOM.pageObjects.LandingPage;
import tryingPOM.pageObjects.LoginPage;
import tryingPOM.pageObjects.TestingConstants;

public class e2e_automation{	
	
	@Test
	
	public void applyingPOM () throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://ecommerce.artoftesting.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));		
		
		String username = "auth_user";
		
		LoginPage loginPage = new LoginPage(driver);
		LandingPage landingPage = loginPage.loginCreds(username);			
		landingPage.findBooks();		
//		landingPage.getProductName(TestingConstants.bookName1);
//		landingPage.addToCart(TestingConstants.bookName1);				
//		landingPage.getProductName(TestingConstants.bookName2);
//		landingPage.addToCart(TestingConstants.bookName2);				
//		landingPage.getProductName(TestingConstants.bookName3);
//		landingPage.addToCart(TestingConstants.bookName3);		
//		landingPage.addMultipleBooks(TestingConstants.booksList);
//		CartPage cartPage = landingPage.CartClick();		
//		Assert.assertTrue(cartPage.verifyBookDisplay(TestingConstants.booksList));	
//		cartPage.CheckOutButton();
//		driver.close();
	}
}
