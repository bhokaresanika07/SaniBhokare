package locator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class TagName {
	
	public static void main(String[] args) throws InterruptedException{
			//open the browser
			ChromeDriver driver=new ChromeDriver();
			
			//maximize the browser
			driver.manage().window().maximize();
			
			//enter into webpage
			driver.get("https://demowebshop.tricentis.com/login");
			
			//waiting condition
			Thread.sleep(2000);
			
			WebElement searchField= driver.findElement(By.tagName("input"));
			
			searchField.sendKeys("Shoes");
			
			Thread.sleep(3000);
			
			driver.close();
	}

}
