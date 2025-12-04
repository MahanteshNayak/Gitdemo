package MahanteshSNayak;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest2 {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
		
		String Prodname="ZARA COAT 3";
		driver.findElement(By.id("userEmail")).sendKeys("mmantu4073@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Mantu@1994");
		driver.findElement(By.id("login")).click();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod=products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(Prodname)).findFirst().orElse(null);
		
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait1.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		wait1.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animated")));
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		List<WebElement> cartproducts= driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match= cartproducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(Prodname));
		 Assert.assertTrue(match);
		 driver.findElement(By.cssSelector(".totalRow button")).click();
		 
		 Actions a=new Actions(driver);
		 a.sendKeys(driver.findElement(By.cssSelector("input[placeholder='Select Country']")), "India").build().perform();
		 
		 
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		 driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();
		 driver.findElement(By.cssSelector("[class*=\"btnn action\"]")).click();
		 String confimessage=driver.findElement(By.className("hero-primary")).getText();
		 
		 Assert.assertTrue(confimessage.equalsIgnoreCase("Thankyou for the order."));
		 driver.close();
		 
		
	
		
		
		
		
		
		
		
		

		
		
		
		
		

	}

}
