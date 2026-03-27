package PopUp;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AvoidNotifications {
	
	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		//command
		options.addArguments("--disable-notification");
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(" https://www.easemytrip.com/");
		
	}

}
