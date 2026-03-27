package TakeScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Twitter {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		String dateTime = LocalDateTime.now().toString().replaceAll(":"," -" );
		 
		String dynamicName="Rashmika"+dateTime;
		
		System.out.println(dynamicName);
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get(" https://x.com/RashimikaA");
		Thread.sleep(5000);
		
		// driver.findElement(By.xpath("//img[@class='css-9pa8cd'][1]").xpath("//div[@class='css-175oi2r r-172uzmj r-1pi2tsx r-13qz1uu r-o7ynqc r-6416eg r-1ny4l3l']"));
		
		 
		 driver.findElement(By.xpath("//img[@class='css-9pa8cd']"));
	    Thread.sleep(1000);

		
		TakesScreenshot ts= (TakesScreenshot) driver;
		
		File from = ts.getScreenshotAs(OutputType.FILE);
		
		File to=new File("D:\\selenium\\"+dynamicName+".png");
		
		FileHandler.copy(from, to);
		Thread.sleep(1000);
		
		driver.close();
		
	}
}
