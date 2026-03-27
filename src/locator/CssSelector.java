package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("http://demowebshop.tricentis.com");
		Thread.sleep(1000);
		
		//driver.findElement(By.id("small-searchterms")).sendKeys("cake");
		//driver.findElement(By.cssSelector("input[value='search']")).click();
		
		driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("cake");
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		Thread.sleep(3000);
		
		driver.close();
	}
}																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																