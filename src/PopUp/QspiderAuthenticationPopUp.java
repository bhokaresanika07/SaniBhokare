package PopUp;

import java.awt.AWTException;

import org.openqa.selenium.chrome.ChromeDriver;

public class QspiderAuthenticationPopUp {
public static void main(String[] args) throws InterruptedException, AWTException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get(" https://demoapps.qspiders.com/ui/alert?sublist=0");
		
		driver.get("https://admin:admin@basic-auth-git-main-shashis-projects-4fa03ca5.vercel.app/");

}
}
