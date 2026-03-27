package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoSite {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get(" https://demo.automationtesting.in/Frames.html");
		Thread.sleep(2000);
		
		driver.switchTo().frame("singleframe");
		//driver.findElement(By.xpath("//input[@fdprocessedid='9syvee']")).sendKeys("SANIKA");
		driver.findElement(By.cssSelector("input[type='text']")).sendKeys("7020127709");
		Thread.sleep(2000);
		
		driver.switchTo().parentFrame();
		driver.findElement(By.id("email")).sendKeys("bhokaresanika07@gmail.com");
		
		
		
	}

}

