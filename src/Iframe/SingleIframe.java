package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingleIframe {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver =new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get(" https://www.dream11.com/fantasy-football");
		Thread.sleep(2000);
		//int argument
		//driver.switchTo().frame(0);
		//Thread.sleep(2000);
		
		//driver.findElement(By.id("regEmail")).sendKeys("7020127709");
		
		//String type
		//driver.switchTo().frame("send-sms-iframe");
		//Thread.sleep(2000);
		
	
		//webelement
		driver.switchTo().frame(iframe);
		 WebElement iframe= driver.findElement(By.className(" send-sms-iframe"));
		Thread.sleep(2000)
		
	
		
		
	}

}
