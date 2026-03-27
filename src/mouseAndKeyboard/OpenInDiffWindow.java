package mouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenInDiffWindow {
	
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement computers = driver.findElement(By.xpath("//a[conrains(text(),'Computers')]"));
		
		Actions act = new Actions(driver);
		
		act.keyDown(Keys.SHIFT).click(computers).perform();
			
	}

}
