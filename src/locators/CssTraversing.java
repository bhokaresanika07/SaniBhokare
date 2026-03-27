package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssTraversing {
	
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get(" https://demowebshop.tricentis.com/");
		
		WebElement cssTrav = driver.findElement(By.cssSelector(".block.block-poll>div>strong"));
		
		System.out.println(cssTrav.getText());
		
	}

}
