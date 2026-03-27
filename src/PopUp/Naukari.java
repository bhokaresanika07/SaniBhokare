package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Naukari {
	
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("naukari.com");
		
		driver.findElement(By.xpath(" //input[@id='name']" )).sendKeys("Sanika Dinkar Bhokare");
		
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("bhokaresanika07@gmail.com");
		
		driver.findElement(By.xpath("//input[id='password']")).sendKeys("sani@1807");
		
		driver.findElement(By.xpath("//input[@id='mobile']")).sendKeys("7020127709");
		
		driver.findElement(By.xpath("//h2[@class='main-3']"));
		
		driver.findElement(By.xpath("//button[@type='button']"));
		
		
		
		
	}

}
