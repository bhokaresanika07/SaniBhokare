package Synchronization;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OmayoExplicitWait {
	

	    public static void main(String[] args) {
	    	
          ChromeDriver driver = new ChromeDriver();
	      driver.manage().window().maximize();
          WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
          driver.get("https://omayo.blogspot.com/");
          wait.until(ExpectedConditions.elementToBeClickable(By.className("dropbtn")));
          driver.findElement(By.className("dropbtn")).click();
          wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Gmail")));
          driver.findElement(By.partialLinkText("Gmail")).click();
          driver.navigate().back();
          wait.until(ExpectedConditions.elementToBeClickable(By.id("timerButton")));
          driver.findElement(By.id("timerButton")).click();
	      wait.until(ExpectedConditions.alertIsPresent());
          Alert alert = driver.switchTo().alert();
          String alertText = alert.getText();
	      System.out.println("Alert message is: " + alertText);
	      alert.accept();
	      driver.close();
            
	    }
	}


