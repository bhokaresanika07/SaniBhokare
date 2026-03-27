package PopUp;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CalenderAfterDays {
	public static void main(String[] args) throws InterruptedException {
		
		LocalDate date= LocalDate.now();
		System.out.println(date);
		LocalDate plusDate = date.plusDays(120);
		System.out.println(plusDate);
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		System.out.println("===========================");
		
		String today = formatter.format(date);
		String afterDate = formatter.format(plusDate);
	
		
		ChromeDriver driver = new ChromeDriver();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		driver.manage().window().maximize();
		driver.get(" https://www.easemytrip.com/" );
		
		//Calender with TextField
		Thread.sleep(2000);
		driver.findElement(By.id("ddate")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[contains(@id, '"+today+"')]")).click();
		Thread.sleep(2000);
		
		//driver.findElement(By.id("fiv_5_30/01/2026")).click();
		driver.findElement(By.id(afterDate))
		//Thread.sleep(2000);
		
		driver.findElement(By.id("divRtnCal")).click();
	
		

	//	driver.findElement(By.id("img2Nex")).click();
    //   
	//	driver.findElement(By.id("img2Nex")).click();
	//	Thread.sleep(2000);
	//	driver.findElement(By.id("img2Nex")).click();
	//	Thread.sleep(2000);
	//	driver.findElement(By.id("six_0_31/05/2026")).click();
	//	Thread.sleep(2000);
		
		for(; ;) {																																										
		try {
			driver.findElement(By.id("six_0_31/05/2026")).click();
			break;
		}catch(Exception e) {
			driver.findElement(By.id("imf2Nex")).click();	
		}
		Thread.sleep(1500);
		}
	}
}
	
	

	
