package tryingPOM.pageObjects;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import tryingPOM.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {

	WebDriver driver;
	
	public LandingPage(WebDriver driver) 
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".Products_item__Za1Q4")
	List<WebElement> bookCatalog;
	
	@FindBy(css=".Header_detailCart__SrHWm")
	WebElement cart;
	
	@FindBy(xpath="(//*[local-name()='svg' and contains(@class,'Products_caret__8Md8')])[2]")
	WebElement incBookCount;
	
	@FindBy(css=".Products_container__XyS2b")
	private WebElement pageTile;
	
	@FindBy(xpath="//div[@class='Products_title__7ggYL']")
	List<WebElement> productTitles;
	
	@FindBy(xpath="//select[contains(@class,'Header_select__8rh')]")
	private WebElement sortdropdown;
	
	@FindBy(xpath="//select[contains(@class,'Header_select__8rh')]//option[2]")
	private WebElement sortBtn2;	
	
	@FindBy(xpath="//select[contains(@class,'Header_select__8rh')]//option[3]")
	private WebElement sortBtn3;	
	
	@FindBy(xpath="//select[contains(@class,'Header_select__8rh')]//option[4]")
	private WebElement sortBtn4;
	
	@FindBy(xpath="//h1[contains(@class,'Header_aot__cfi4p')]")
	WebElement header;
	
	By booksBy = By.cssSelector(".Products_item__Za1Q4");
	By sortBtn = By.xpath("//select[contains(@class,'Header_select__8rhX')]");
	
	public List<WebElement> findBooks()
	{
		waitForElementToAppear(booksBy);
		return bookCatalog;
	}
	
	public WebElement getProductName(String bookName)
	{
		WebElement dQ = findBooks().stream().filter(z->
		z.findElement(By.cssSelector(".Products_title__7ggYL")).getText().equals(bookName)).findFirst().orElse(null);
		return dQ;
	}
	
	public void addToCart(String books)
	{
		WebElement prod = getProductName(books);
		prod.findElement(By.cssSelector(".Products_btn__d42eV")).click();
	}
	
	public CartPage CartClick()
	{
		cart.click();
		return new CartPage(driver);
	}
	
	public boolean verifyLogin()
	{
		return pageTile.isDisplayed();
	}
	
	public void clickSort2()
	{
		sortdropdown.click();
		waitForElementToAppear(sortBtn);
		sortBtn2.click();
	}
	
	public void clickSort3()
	{
		sortdropdown.click();
//		waitForElementToAppear(sortBtn);
		sortBtn3.click();
	}
	
	public void clickSort4()
	{
		sortdropdown.click();
		sortBtn4.click();
	}
	
	public List<WebElement> getProductTitles()
	{
		return productTitles;
	}
	
	public void  headerbtn()
	{
		header.click();
	}
	
	public WebElement getIncrementBtn()
	{
		return incBookCount;
	}

	public void ClickMultipleTimes(WebElement element, int count) {
	    Actions actions = new Actions(driver);
	    for (int i = 0; i < count; i++) {
	        actions.click(element).perform();
	    }
	}
	
}
