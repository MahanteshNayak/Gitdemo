package MahanteshNayak.AbstractComponents;
import MahanteshSNayak.pageobjects.CartPage;



import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class AbstractComponent {
	
	WebDriver driver;
	public AbstractComponent(WebDriver driver) {
		super();
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
		
	}
	@FindBy(css="[routerlink*='cart']")
	 WebElement cartheader;

	public void waitforelementstoappear(By findBy)
	{

	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public void waitforelementstoDisappear(WebElement ele)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	
	public CartPage goTocartpage()
	{
		cartheader.click();
		CartPage cartpage=new CartPage(driver);
		return cartpage;
		
	}
}
