package locator;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
public class Register {
	public static void main(String[] args) throws InterruptedException{
		Random r=new Random();
		int num=r.nextInt(1000);
		System.out.println(num);
		
		String email="bhokaresanika07"+num+"@gmail.com";
		System.out.println(email);
		
		
		//open
		ChromeDriver driver= new ChromeDriver();
		//Maximize
		driver.manage().window().maximize();
		//enter
		driver.get("\"\"https://demowebshop.tricentis.com");
		Thread.sleep(2000);
		driver.findElement(By.className("ico-register")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("gender-female")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.name("firstName")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.name("lastName")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("email")).sendKeys("bhokaresanika07@gmail.com")
		Thread.sleep(2000);
		
		driver.findElement(By.className("password")).sendKeys("sani@18")
		Thread.sleep(2000);
		
		driver.findElement(By.className("confirm password")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("register-button")).click();
		
		
		
		driver.close();
		
	
	}

}
