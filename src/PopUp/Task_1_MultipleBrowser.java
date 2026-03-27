package PopUp;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task_1_MultipleBrowser {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/khand/Downloads/MultipleWindow.html");
		Thread.sleep(2000);
		
		driver.manage().window().maximize();
		
		driver.get("https://www.barbequenation.com/");
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		
		act.keyDown(Keys.TAB);
		Thread.sleep(1000);
		act.keyDown(Keys.TAB);
		Thread.sleep(1000);
		act.keyDown(Keys.ENTER);
		Thread.sleep(2000);
		driver.quit();
	}

}
