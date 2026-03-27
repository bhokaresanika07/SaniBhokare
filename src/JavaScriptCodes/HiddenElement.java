package JavaScriptCodes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenElement {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("");
		Thread.sleep(3000);
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		 WebElement disableElement = driver.findElement(By.id("datapicker1"));
		 js.executeScript("arguments[0].value'02/21/2026'", disableElement);
				
	}

}
