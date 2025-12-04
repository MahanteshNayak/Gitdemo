package MahanteshSNayak.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import MahanteshNayak.AbstractComponents.AbstractComponent;

public class ProductCatalog extends AbstractComponent {
	
	
	WebDriver driver;
  public ProductCatalog(WebDriver driver)
  {
	  super(driver);
	  this.driver=driver;
	  PageFactory.initElements(driver, this);
  }
  
  @FindBy(css=".mb-3")
  List<WebElement> products;
  
  @FindBy(css=".ng-animated")
  WebElement spinner;
  
  By prodctsby=By.cssSelector(".mb-3");
  
  By addToCart=By.cssSelector(".card-body button:last-of-type");
  By Toast=By.cssSelector("#toast-container");
  
  public List<WebElement> getprodctlist()
  {
	  waitforelementstoappear(prodctsby);
	  return products;
  }

 public WebElement getproductbyname(String Prodname)
 {
	 WebElement prod=products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(Prodname)).findFirst().orElse(null);
	 return prod;
 }

  public void addProductTocart(String Prodname)
  {
	  WebElement prod=getproductbyname(Prodname);
	  prod.findElement(addToCart).click();
	  waitforelementstoappear(Toast);
	  waitforelementstoDisappear(spinner);
	  
	  
  }
}
  
  
  
 
  
 
  
  
  

