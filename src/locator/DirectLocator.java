package locator;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
public class DirectLocator {
	public static void main(String[] args) throws InterruptedException{
		//open the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize
		driver.manage().window().maximize();
		//enter
		driver.get("\"https://demowebshop.tricentis.com/login");
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("Desktop");
		Thread.sleep(1000);
		driver.findElement(By.id("pollanswers-1")).click();
	}
	

}

