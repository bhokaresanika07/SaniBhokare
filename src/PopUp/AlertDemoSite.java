package PopUp;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemoSite {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		Thread.sleep(2000);
		
		//driver.findElement(By.className("btn btn-danger")).click();
		//Thread.sleep(2000);
	   //	Alert alt = driver.switchTo().alert();
		//System.out.println(alt.getText());
		//alt.accept();
		  
		//driver.findElement(By.xpath(" //a[contains(text(),'Alert with OK & Cancel')] ")).click();
	   //	driver.findElement(By.cssSelector(".btn.btn-primary")).click();
		//Thread.sleep(2000);
	     //driver.switchTo().alert().dismiss();
		
		driver.findElement(By.xpath("/html/body/div/div/div/div/div/ul/li[3]/a")).click();
		driver.findElement(By.xpath("//button[contains(text(),'click the button to demonstrate the prompt box')]")).click();
		Alert alt = driver.switchTo().alert();
		alt.sendKeys("Sanika");
		
	
		
		
		
		
	}

}
