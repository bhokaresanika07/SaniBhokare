package DropDownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class VerifyDropDown {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/khand/Downloads/demo%20(1).html");
		Thread.sleep(3000);
		
	WebElement single = driver.findElement(By.id("standard_cars"));
	Select sel = new Select(single);
	if(sel.isMultiple()) {
		System.out.println("i can perform deselect");
	}
	else
	{
		System.out.println("i cant perform deselect");
	}
	driver.close();
	
	}

}
