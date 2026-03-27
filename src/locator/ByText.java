package locator;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
public class ByText {
	public static void main(String[] args) throws InterruptedException{
		
		ChromeDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com");
	
		Thread.sleep(2000);
		//linktext
		//driver.findElement(By.linkText("Shopping cart")).click();
		
		//partialtext
		driver.findElement(By.partialLinkText("Shopping")).click();
		 
		driver.findElement(By.partialLinkText(null))
	}

}
