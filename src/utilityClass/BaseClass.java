package utilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	
	public static ChromeDriver driver=null;
	
	public static void precondition() {
		
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get(" https://demowebshop.tricentis.com/");
		
	}
	public static void login() {
		
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("bhokaresanika07@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("123456");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		
	}
	public static void logout() {
		driver.findElement(By.className("ico-logout")).click();
	}
	public static void precondition1() {
		driver.close();
		
	}
		

}
