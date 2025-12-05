package tryingPOM;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class POM1 {
	
	@Test

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://ecommerce.artoftesting.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		String bookName1= "The Great Gatsby";
		String bookName2 = "Don Quixote";
		String bookName3 = "The Alchemist";
		
		driver.findElement(By.cssSelector(".Login_btn__pALc8")).click();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".Products_item__Za1Q4")));
		List <WebElement> books = driver.findElements(By.cssSelector(".Products_item__Za1Q4"));
		
		WebElement gatsBy = books.stream().filter(y->
		y.findElement(By.cssSelector(".Products_title__7ggYL")).getText().equals(bookName1)).findFirst().orElse(null);
		gatsBy.findElement(By.cssSelector(".Products_btn__d42eV")).click();
		
		books = driver.findElements(By.cssSelector(".Products_item__Za1Q4"));		
		
		WebElement dQ = books.stream().filter(z->
		z.findElement(By.cssSelector(".Products_title__7ggYL")).getText().equals(bookName2)).findFirst().orElse(null);
		dQ.findElement(By.cssSelector(".Products_btn__d42eV")).click();
		
		books = driver.findElements(By.cssSelector(".Products_item__Za1Q4"));
		
		WebElement aC = books.stream().filter(x->
		x.findElement(By.cssSelector(".Products_title__7ggYL")).getText().equals(bookName3)).findFirst().orElse(null);
		aC.findElement(By.cssSelector(".Products_btn__d42eV")).click();
		
		driver.findElement(By.cssSelector(".Header_detailCart__SrHWm")).click();
		
		WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait1.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".Table_tbody__e2ZxB td")));
		
		List <WebElement> cartSection = driver.findElements(By.cssSelector(".Table_tbody__e2ZxB td"));	
		
		Boolean match = cartSection.stream().anyMatch(z->z.getText().equalsIgnoreCase(bookName1));
		Assert.assertTrue(match);
		driver.findElement(By.xpath("//button[text()='Checkout']")).click();
		
		
		
		//tbody tr:nth-child(1)
		
		
		
		
		
		
		
		
		

	}

}
