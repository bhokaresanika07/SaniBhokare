package PopUp;

import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AgodaClickTodayAndAfter150Days {
	
public static void main(String[] args) throws InterruptedException {
		

		ChromeOptions options =new ChromeOptions();
        options.addArguments("--disable-notifications");
		
		LocalDate date=LocalDate.now();
		System.out.println(date);
		
		LocalDate pluseDate=date.plusDays(150);
		
		System.out.println(pluseDate);
		
		
		System.out.println("===============================================");
		System.out.println(pluseDate);
		System.out.println(date);
	
		
		ChromeDriver driver=new ChromeDriver(options);
		
		driver.manage().window().maximize();
		
		driver.get("https://www.agoda.com/");
		Thread.sleep(2000);

		driver.findElement(By.xpath("//div[@id='check-in-box']")).click();
		Thread.sleep(2000);
		
		//click date backward one time because it shows one month in future
		driver.findElement(By.xpath("(//span[@class='aa8f8-inline-flex aa8f8-align-baseline'])[5]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[contains(@data-selenium-date,'"+date+"')]")).click();
		Thread.sleep(2000);
		
		for(; ;)
		try {
			
			driver.findElement(By.xpath("//span[contains(@data-selenium-date,'"+pluseDate+"')]")).click();
			break;
			
		} catch (Exception e) {
			
			driver.findElement(By.xpath("(//span[@class='aa8f8-inline-flex aa8f8-align-baseline'])[6]")).click();

		}
		Thread.sleep(2000);
		
	
	}
	}


