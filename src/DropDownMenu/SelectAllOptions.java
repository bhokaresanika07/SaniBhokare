package DropDownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectAllOptions {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/khand/Downloads/demo%20(1).html");
		Thread.sleep(3000);
		
		 WebElement multi = driver.findElement(By.id("multiple_cars"));
		 Select sel = new Select(multi);
		 int i=0;
		 List<WebElement> options = sel.getOptions();
		 for(WebElement web : options) {
			 sel.selectByIndex(i++);
			 Thread.sleep(1000);
		 }
	}

}
