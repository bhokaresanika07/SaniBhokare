package TakeScreenShot;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dream11 {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get(" https://www.dream11.com/fantasy-football");
		Thread.sleep(2000);
		
		driver.findElement(By.id("regEmail")).sendKeys("7020127709");
		Thread.sleep(2000);
		
		driver.close();
		
		
	}
	
	

}
