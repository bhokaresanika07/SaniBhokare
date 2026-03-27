package PopUp;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleChildWindowPopUp {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("file:///C:/Users/khand/Downloads/MultipleWindow.html");
		Thread.sleep(2000);
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@type='button']")).click();
		Thread.sleep(2000);
		
		
		
		String parentHandle = driver.getWindowHandle();
		
		
		Set<String> allHandle = driver.getWindowHandles();
		
		for(String handle : allHandle) {
			driver.switchTo().window(handle);
			
			String url = driver.getCurrentUrl();
			System.out.println(url);
			
		}
		driver.quit();
	}

}
