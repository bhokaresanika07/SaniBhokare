package mouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get(" https://demo.automationtesting.in/Static.html");
		
		WebElement scroll= driver.findElement(By.xpath("//img[@id='node']"));
		
		WebElement source = driver.findElement(By.id("mongo"));
		
		WebElement target = driver.findElement(By.id("droparea"));
		
		Actions act = new Actions(driver);
		
		//act.dragAndDrop(source,target).perform();
		
		act.scrollToElement(scroll).perform();
		
		
		act.clickAndHold(source).release(target).perform();
		
	
	}

}
