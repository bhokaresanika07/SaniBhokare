package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class QspiderFileUpload {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get(" https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//p[text()='Ul Testing Concepts']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//section[text()='File Uploads']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("fullName")).sendKeys("Sanika");
		Thread.sleep(1000);
		
		 driver.findElement(By.id("emailId")).sendKeys("smayuri720@gmail.com");
	        Thread.sleep(1000);
	        
	        driver.findElement(By.id("password")).sendKeys("Mayuri@1505");
	        Thread.sleep(1000);
	        
	        driver.findElement(By.id("mobile")).sendKeys("9607073625");
	        Thread.sleep(1000);
	        
	        driver.findElement(By.id("city")).sendKeys("Pune");
	        Thread.sleep(1000);
	        
	        WebElement sendWordFile = driver.findElement(By.xpath("//input[@type='file']"));
			sendWordFile.sendKeys("D:\\Resume\\Mayuri_Suryawanshi_Resume.docx");
			
			driver.findElement(By.xpath("//option[text()='HTML']")).click();
			Thread.sleep(1000);
			
			driver.findElement(By.id("alert")).click();
			Thread.sleep(1000);
			
			driver.close();
			
	        

		}
}
