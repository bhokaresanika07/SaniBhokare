package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnWishlist {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		
	WebElement login=driver.findElement(By.className("ico-login"));
	
	login.click();
	
	Thread.sleep(3000);
	
	WebElement shopingCart = driver.findElement(By.className("cart-label"));
	
	shopingCart.click();
	
	Thread.sleep(3000);
	
	WebElement wishlist = driver.findElement(By.className("cart-label"));
	
	wishlist.click();
	
	Thread.sleep(3000);
	}

}
