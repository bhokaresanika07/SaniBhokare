package WebdriverMethod;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task_2_MultipleElements {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		 List<WebElement> Footer = driver.findElements(By.xpath("//div[@class=\"column follow-us\"]/ul/li/a"));
		 
		 for(WebElement web : Footer) {
			 web.click();
			 Thread.sleep(2000);
			 driver.navigate().back();
			 Thread.sleep(1000);
		 }
	}

}
