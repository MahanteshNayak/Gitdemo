package MahanteshSNayak.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import MahanteshNayak.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
	
	
	WebDriver driver;
  public CartPage(WebDriver driver)
  {
	  super(driver);
	  this.driver=driver;
	  PageFactory.initElements(driver, this);
  }
  
  @FindBy(css=".cartSection h3")
  List<WebElement> cartproducts;
  
  @FindBy(css=".totalRow button")
  WebElement checkoutfile;
  
  By prodctsby=By.cssSelector(".mb-3");
  
  By addToCart=By.cssSelector(".card-body button:last-of-type");
  By Toast=By.cssSelector("#toast-container");
  
  public Boolean VerifyProductDisplay(String Prodname)
  {
	  Boolean match= cartproducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(Prodname));
	  return match;
  }
	 

 

  public checkoutpage goToCheckout()
  {
	  checkoutfile.click();
	  checkoutpage checkOUTpage=new checkoutpage(driver);
			  return checkOUTpage;
	  
  }
}
  
  
  
 
  
 
  
  
  

