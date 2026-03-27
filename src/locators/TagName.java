package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagName {
	
	public static void main(String[] args) throws InterruptedException {
		 
		//to open the browser
		ChromeDriver driver = new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//enter into webpage
		driver.get(" https://demowebshop.tricentis.com");
		
		Thread.sleep(2000);
		
		//WebElement searchField = driver.findElement(By.tagName("input"));
		//searchField.sendKeys("shoes");
		
		
		WebElement searchBar= driver.findElement(By.tagName("input"));
		searchBar.sendKeys("iphone");
		Thread.sleep(2000);
		
		driver.close();
			
	}

}
