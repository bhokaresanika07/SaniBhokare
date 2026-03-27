package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkText {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver =new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		
		//driver.findElement(By.linkText("Shopping cart")).click();
		
		driver.findElement(By.partialLinkText("Shopping cart")).click();
		
		
		Thread.sleep(3000);
		
		driver.close();		
	}
}
