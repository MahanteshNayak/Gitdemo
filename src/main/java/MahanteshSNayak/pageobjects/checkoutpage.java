package MahanteshSNayak.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import MahanteshNayak.AbstractComponents.AbstractComponent;

public class checkoutpage extends AbstractComponent {
      
	WebDriver driver;
	public checkoutpage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		  PageFactory.initElements(driver, this);
	}
	
	 @FindBy(css="input[placeholder='Select Country']")
	  WebElement country;
	 
	 @FindBy(css=" [class*=\\\"btnn action\\\"]")
	  WebElement submit;
	 
	 @FindBy(css=".ta-item:nth-of-type(2)")
	  WebElement selectcountry;
	 
	 By results=By.cssSelector(".ta-results");
	 
	 public void selectcountry(String countryname)
	 {
		 Actions a=new Actions(driver);
		 a.sendKeys(country, countryname).build().perform();
		 
		 
		 waitforelementstoappear(By.cssSelector(".ta-results"));
		 selectcountry.click();
		
	 }
	 public ConfirmationPage submitorder()
	 {
		 submit.click();
		 return new ConfirmationPage(driver);
	 }
}
