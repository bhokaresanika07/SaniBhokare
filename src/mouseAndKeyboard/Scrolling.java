package mouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {
		public static void main(String[] args) {
			
			ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://demo.automationtesting.in/Static.html");
			
			WebElement scroll = driver.findElement(By.xpath("//img[@id='node']"));
			
			Actions act = new Actions(driver);
			
			act.scrollToElement(scroll).perform();
			
				
		}
}

