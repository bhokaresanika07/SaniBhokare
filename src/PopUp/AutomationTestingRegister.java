package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomationTestingRegister {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(" https://demo.automationtesting.in/Register.html");
		
		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Sanika");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Bhokare");
		Thread.sleep(2000);
		
		driver.findElement(By.tagName("textarea" )).sendKeys("Kalyan Peth Tal-Junnar Dist.Pune");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("bhokaresanika07@gmail.com");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("7020127709");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@value='FeMale']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@value='Movies']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("msdd")).sendKeys("English");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[contains(text,'English')]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//label[contains(text(),'Skills']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//option[@value='Java']")).sendKeys("Java");
		Thread.sleep(2000);
		
		driver.findElement(By.id("countries")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//option[@value='India']")).sendKeys("India");
		Thread.sleep(2000);
		
		
		driver.findElement(By.id("yearbox")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//option[@value='2004']")).sendKeys("2004");
		Thread.sleep(2000);
		
		driver.findElement(By.name("Month")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//option[@value='July']")).sendKeys("July");
		Thread.sleep(2000);
		
		
		driver.findElement(By.id("daybox")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//option[@value='18']")).sendKeys("18");
		Thread.sleep(2000);
		
		driver.findElement(By.id("firstpassword")).sendKeys("sani@2004");
		Thread.sleep(2000);
		
		driver.findElement(By.id("secondpassword")).sendKeys("sani@2004");
		Thread.sleep(2000);
		
		driver.findElement(By.id("submitbtn")).click();
		Thread.sleep(2000);
		

		
		
		
	}

}
