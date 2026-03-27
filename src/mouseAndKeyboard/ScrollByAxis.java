package mouseAndKeyboard;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollByAxis {
	
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get(" https://demowebshop.tricentis.com/");
		
		Actions act = new Actions(driver);
		
		act.scrollByAmount(0, 1000).perform();
			
	}

}
