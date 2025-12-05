package tryingPOM.tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import tryingPOM.TestComponents.BaseTest;
import tryingPOM.pageObjects.CartPage;
import tryingPOM.pageObjects.LandingPage;
import tryingPOM.pageObjects.LoginPage;
import tryingPOM.pageObjects.TestingConstants;

public class ErrorValidations extends BaseTest{

	@Test(groups={"Errorhandling"})
	public void loginErrorValidation()
	{
		String userName = "spam_user";		
		loginPage.loginCreds(userName);
		Assert.assertEquals("Invalid username  password!", loginPage.getErrorMessage());
	}

	@Test
	public void loginVerifiedValidation()
	{
		String userName = "auth_user";		
		LandingPage landingPage = loginPage.loginCreds(userName);
		Assert.assertTrue(landingPage.verifyLogin());
	}
	
	@Test
	public void productVerifiedValidation()
	{
		LoginPage loginPage = new LoginPage(driver);
		LandingPage landingPage = loginPage.loginCreds("auth_user");			
		landingPage.findBooks();		
		landingPage.getProductName(TestingConstants.bookName1);
		landingPage.addToCart(TestingConstants.bookName1);				
		CartPage cartPage = landingPage.CartClick();
	}
	
	@Test(groups={"Errorhandling"})
	public void productErrorValidation()
	{
		String bookname4 = "As man think";
		LoginPage loginPage = new LoginPage(driver);
		LandingPage landingPage = loginPage.loginCreds("auth_user");			
		landingPage.findBooks();		
		landingPage.getProductName(bookname4);
		landingPage.addToCart(bookname4);				
		CartPage cartPage = landingPage.CartClick();
	}
}
