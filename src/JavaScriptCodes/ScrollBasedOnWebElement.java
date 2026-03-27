package JavaScriptCodes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollBasedOnWebElement {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("http://omayo.blogspot.com/");
		Thread.sleep(3000);
		
		JavascriptExecutor js= (JavascriptExecutor) driver;
	    WebElement dropDown = driver.findElement(By.className("dropbtn"));
	    js.executeScript("arguments[0],scrollIntoView( true);",dropDown);
		
	}
}
