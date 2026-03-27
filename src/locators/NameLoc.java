package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class NameLoc {
	
	public static void main(String[] args)  throws InterruptedException{
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get(" https://demowebshop.tricentis.com/");
		
		driver.findElement(By.name("q")).sendKeys("shirt");
		Thread.sleep(2000);
		
		driver.close();
		
		
		
	}

}
