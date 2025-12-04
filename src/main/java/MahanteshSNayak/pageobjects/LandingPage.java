package MahanteshSNayak.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import MahanteshNayak.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent  {
	
	
	WebDriver driver;
  public LandingPage(WebDriver driver)
  {
	  super(driver);
	  this.driver=driver;
	  PageFactory.initElements(driver, this);
  }
  
  @FindBy(id="userEmail")
  WebElement userEmail;
  
  @FindBy(id="userPassword")
  WebElement userPassword;
  
  @FindBy(id="login")
  WebElement Submit;
  
  public ProductCatalog loginapplication(String email,String password)
	  {
		  userEmail.sendKeys(email);
		  userPassword.sendKeys(password);
		  Submit.click();
		  ProductCatalog productcatalog=new ProductCatalog(driver);
		return productcatalog;
		  
	  }
  
  public void goTo()
  {
	  driver.get("https://rahulshettyacademy.com/client");
  }
  }
  
  

