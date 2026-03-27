package PopUp;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class Task_3_MultipleBrowser {
	
	public static void main(String[] args) throws InterruptedException, AWTException, IOException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/khand/Downloads/MultipleWindow.html");
		
		Thread.sleep(2000);
		
		driver.manage().window().maximize();
		
		driver.get("https://www.olivegarden.com/home");
		Thread.sleep(2000);
		
		Robot bot = new Robot();
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		
		bot.keyRelease(KeyEvent.VK_TAB);
	
		bot.keyRelease(KeyEvent.VK_ENTER);
		
		driver.findElement(By.xpath("//a[text()='Log In']")).click();
		Thread.sleep(2000);
		TakesScreenshot ts = (TakesScreenshot) driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\SeleniumFile.png");
		FileHandler.copy(from, to);
		driver.quit();
	
	}

}
