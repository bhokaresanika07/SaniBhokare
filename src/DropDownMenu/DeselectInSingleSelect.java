package DropDownMenu;

import org.openqa.selenium.chrome.ChromeDriver;

public class DeselectInSingleSelect {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/khand/Downloads/demo%20(1).html");
		Thread.sleep(3000);
		
		
	}

}
