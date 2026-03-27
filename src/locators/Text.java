package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Text {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		
		//linkText
		//driver.findElement(By.linkText("Shopping cart")).click();
		
		//partialLinkText
		driver.findElement(By.partialLinkText("cart")).click();
		
		
	}
	
	
}
