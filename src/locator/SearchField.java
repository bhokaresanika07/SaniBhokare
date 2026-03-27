package locator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class SearchField {
	public static void main(String[] args) throws InterruptedException{
		//open the browser
		ChromeDriver driver=new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		//enter into webpage
		driver.get("https://demowebshop.tricentis.com/login");
		
		WebElement searchField= driver.findElement(By.tagName("input"));
		
		searchField.sendKeys("shoes");
		
		driver.findElement(By.className("button-1")).click();
		Thread.sleep(3000);
		driver.close();
	}
		
}
