package Assignment;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Footer {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 
		 driver.get("https://demowebshop.tricentis.com");
		 Thread.sleep(2000);
		 
		 driver.findElement(By.linkText("facebook")).click();
		 driver.findElement(By.linkText("twiter")).click();
		 driver.findElement(By.linkText("RSS")).click();
		 driver.navigate().back();
		 driver.findElement(By.linkText("youtube")).click();
		 driver.findElement(By.linkText(""));
		 Thread.sleep(2000);
		 
		 driver.close();
		 
	}

}
