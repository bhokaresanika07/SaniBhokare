package PopUp;

import org.openqa.selenium.chrome.ChromeDriver;

public class Task_2_MultipleBrowser {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/khand/Downloads/MultipleWindow.html");
		Thread.sleep(2000);
		
		driver.manage().window().maximize();
		
		driver.get("https://www.barbequenation.com/");
		
		driver.get("https://www.olivegarden.com/home");
		
		driver.get("https://www.giallozafferano.com/");
		
		driver.manage().window().minimize();
		
		driver.get("https://www.barbequenation.com/");
		
		driver.get("https://www.olivegarden.com/home");
		
		driver.get("https://www.giallozafferano.com/");
		
		driver.close();
		
		
	}

}
