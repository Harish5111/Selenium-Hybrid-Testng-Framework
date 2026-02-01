package pageObjects;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents{
			
		WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".Table_tbody__e2ZxB td")
	List<WebElement> bookeles;
	
	@FindBy(xpath="//button[text()='Checkout']")
	WebElement checkOut;
	
	@FindBy(xpath="//*[local-name()='svg' and contains(@class, 'Table_cancel__buDhf')]")
	WebElement productCancellation;
	
	@FindBy(xpath="//td[text()='To Kill a Mockingbird']/following-sibling::td[2]")
	WebElement bookCount;
	
	@FindBy(xpath="//span[@class='Header_myCart__IRDyS']")
	WebElement cartCount;
	
	By bookTable = (By.cssSelector(".Table_tbody__e2ZxB td"));
	
	public List<WebElement> verifybooks()
	{
		waitForElementToAppear(bookTable);
		return bookeles;
	}
	
	
    public boolean isBookPresent(String book)
    {
    	Boolean match = bookeles.stream().anyMatch(z-> z.getText().equalsIgnoreCase(book)); 
    	return match;
    }
	
	public ConfirmationPage CheckOutButton()
	{
		checkOut.click();
		return new ConfirmationPage(driver);
	}
	
	public void bookCancellation()
	{
		productCancellation.click();
	}
	
	public String getBookCount()
	{
		return bookCount.getText();
	}
	
	public String getCartCount()
	{
		return cartCount.getText();
	}
}
