package Assignment;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {
	public static void main(String[] args) throws InterruptedException{
ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com");
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("create")).click();
		driver.findElement(By.name("firstname")).sendKeys("sanika");
		driver.findElement(By.name("lastname")).sendKeys("Bhokare");
		driver.findElement(By.id("day")).sendKeys("18");
		driver.findElement(By.id("month")).sendKeys("July");
		driver.findElement(By.id("year")).sendKeys("2004");
		
		driver.findElement(By.className("_58mt")).click();
		driver.findElement(By.name("bhs_email_")).sendKeys("bhokaresanika07@gmail.com");
		driver.findElement(By.id("password_step_input")).sendKeys("pass@134");
		driver.findElement(By.name("websubmit")).click();
		
		
	}

}
