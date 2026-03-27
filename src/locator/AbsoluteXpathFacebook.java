package locator;
import org.openqa.selenium.By;

import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteXpathFacebook {
public static void main(String[] args) throws InterruptedException{
		
		ChromeDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com");
	    Thread.sleep(2000);
	    
	    driver.findElement(By.cssSelector("._42ft _4jy0 _6lti _4jy2 selected _51sy")),click();
}

}
