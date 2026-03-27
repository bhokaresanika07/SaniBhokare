package DropDownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;



public class MultiSelect {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/khand/Downloads/demo%20(1).html");
		Thread.sleep(3000);
		
		 WebElement Multi = driver.findElement(By.id("multiple_cars"));
		 
		 Select sel = new Select(Multi);
		 sel.selectByVisibleText("Jaguar");
		 Thread.sleep(2000);
		 sel.selectByValue("lr");
		 Thread.sleep(2000);
		 sel.selectByIndex(7);
	}

}
