package Iframe;

import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleIframe {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demo.automationtesting.in/Frames.html");
		Thread.sleep(2000);
		
		driver.findElement(null)
		
		
		
	}

}
