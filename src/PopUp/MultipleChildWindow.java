package PopUp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.zeromq.ZStar.Set;

public class MultipleChildWindow {
	

		public static void main(String[]arg ) throws InterruptedException  {
			
			String excepted_url="https://x.com/";
			ChromeDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.get("https://demowebshop.tricentis.com/");
			String parentHandle= driver.getWindowHandle();
			System.out.println(parentHandle);
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
			Actions act = new Actions(driver);
			act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='facebook']")));
			driver.findElement(By.xpath("//a[text()='facebook']")).click();
			Thread.sleep(200);
			driver.findElement(By.xpath("//a[text()='Twitter']")).click();
			Thread.sleep(200);

			driver.findElement(By.xpath("//a[text()='YouTube']")).click();
			Thread.sleep(200);

			driver.findElement(By.xpath("//a[text()='Google+']")).click();
		    Set <String> allHandles = driver.getWindowHandles();
			Thread.sleep(200);
			for(String str : allHandles)  {
				String actual_url = driver.getCurrentUrl();
				if(excepted_url.equals(actual_url)) {
					Thread.sleep(2000);
					driver.findElement(By.xpath("//span[text()='Create account']")).click();
					
				}
				Thread.sleep(2000);
			}

			
		}
}
