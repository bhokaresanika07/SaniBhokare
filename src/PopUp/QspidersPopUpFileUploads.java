package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class QspidersPopUpFileUploads {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get(" https://demoapps.qspiders.com/ui/alert?sublist=0");
		
		driver.findElement(By.id("fullName")).sendKeys("Sanika Dinkar Bhokare");
		
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("bhokaresanika07@gmail.com");
		
		driver.findElement(By.id("password")).sendKeys("123456");
		
		driver.findElement(By.id("mobile")).sendKeys("7020127707");
		
		driver.findElement(By.id("city")).sendKeys("Pune");
		
		driver.findElement(By.xpath("//input[@type='file']"));
		
		driver.findElement(By.cssSelector(".block.font-bold\""));
		
	}
}
