
package TakeScreenShot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebPageScreenShot {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get(" https://www.swiggy.com/" );
		Thread.sleep(5000);
		
		TakesScreenshot ts =(TakesScreenshot) driver;
		
		File from = ts.getScreenshotAs(OutputType.FILE);
		
		File to=new File(" C:\\JavaSelenium\\swiggy.jpg");
		
		FileHandler.copy(from, to);
		Thread.sleep(1000);
		
		driver.close();
		
		
		
		
		
	}

}
