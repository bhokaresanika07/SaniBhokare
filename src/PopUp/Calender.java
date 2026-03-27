package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		//driver.get(" https://demo.automationtesting.in/Datepicker.html");
		
		//Thread.sleep(3000);
		
		//Calender with textfield - Avoid 
		//driver.findElement(By.id("datepicker2")).sendKeys("05/26/2026");
		
		
		//Calender with disabled textfield
		//Thread.sleep(2000);
		//driver.findElement(By.className("col-xs-1")).click();
		//Thread.sleep(1000);
		//driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();
		
		//Calender without textfield
		driver.get(" https://www.easemytrip.com/");
		
		driver.findElement(By.id("ddate")).click();
		
		driver.findElement(By.id("snd_6_14/02/2026")).click();
		
	}

}
