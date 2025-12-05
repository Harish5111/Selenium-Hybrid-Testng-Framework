package tryingPOM.pageObjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import tryingPOM.AbstractComponents.AbstractComponents;

public class LoginPage extends AbstractComponents {
	
	WebDriver driver;
//	String userName = "auth_user";
//	String psw = "auth_password";
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".Login_btn__pALc8")
	public WebElement userLogin;
	
	@FindBy(css="input[id*='uname']")
	public WebElement name;
	
	@FindBy(css="input[id*='pass']")
	public WebElement password;
	
	@FindBy(css=".Login_errorSpan__8y5Dk")
	WebElement errormessage;
	
	By auth = By.cssSelector("input[id*='uname']");
	By ermsg = By.cssSelector(".Login_errorSpan__8y5Dk");
	
	public LandingPage loginCreds(String username)
	{
		name.clear();
		password.clear();
		waitForElementToAppear(auth);
		name.sendKeys(username);	
		userLogin.click();
		return new LandingPage(driver);
	}

	public String getErrorMessage()
	{
		waitForElementToAppear(ermsg);
		return errormessage.getText();
	}
	
	public void goTo()
	{
		driver.get("https://ecommerce.artoftesting.com/");
	}
	
	

}
