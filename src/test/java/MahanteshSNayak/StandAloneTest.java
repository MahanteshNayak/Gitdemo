package MahanteshSNayak;

import java.time.Duration;

import java.util.List;
import org.openqa.selenium.TimeoutException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import MahanteshSNayak.pageobjects.ConfirmationPage;
import MahanteshSNayak.pageobjects.LandingPage;
import MahanteshSNayak.pageobjects.ProductCatalog;
import MahanteshSNayak.pageobjects.CartPage;
import MahanteshSNayak.pageobjects.checkoutpage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException{{
		String Prodname="ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		LandingPage landingpage=new LandingPage(driver);
		
		landingpage.goTo();
		ProductCatalog productcatalog=landingpage.loginapplication("mmantu4073@gmail.com", "Mantu@1994");
		
		List<WebElement> products=productcatalog.getprodctlist();
		productcatalog.addProductTocart(Prodname);
	
		CartPage cartpage=productcatalog.goTocartpage();
		Boolean match=cartpage.VerifyProductDisplay(Prodname);
		 Assert.assertTrue(match);
		
		checkoutpage  checkOUTpage=cartpage.goToCheckout();
		 checkOUTpage.selectcountry("INDIA");
		 checkOUTpage.submitorder();
		 ConfirmationPage confirmationpage=checkOUTpage.submitorder();
		 
		 
	
		 String confimessage=confirmationpage.getComfirmationmessage();
		 
		 Assert.assertTrue(confimessage.equalsIgnoreCase("Thankyou for the order."));
		 driver.close();
		 
		
	
		
		
		
		
		
		
		
		

		
		
		
		
		

	}

}
}
