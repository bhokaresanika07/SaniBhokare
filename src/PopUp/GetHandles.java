package PopUp;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.sun.tools.classfile.Opcode.Set;

public class GetHandles {
	
		
		public static void main(String[]arg ) throws InterruptedException  {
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
			Set allHandles= (Set) driver.getWindowHandles();
			for(String str : allHandles) {
				
				System.out.println(str);
			}
			

	}
	}


