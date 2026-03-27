package PopUp;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class DwsChildWindowPopUp {
	
		  public static void main(String[] args) throws InterruptedException, IOException {

		      ChromeDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		        driver.get("https://demowebshop.tricentis.com/");

		        String parentHandle = driver.getWindowHandle();

		        
		        Actions act = new Actions(driver);
		        act.sendKeys(Keys.PAGE_DOWN).perform();

		      
		        driver.findElement(By.xpath("//a[text()='Facebook']")).click();
		        Thread.sleep(2000);
		        driver.findElement(By.xpath("//a[text()='Twitter']")).click();
		        Thread.sleep(2000);

		        driver.findElement(By.xpath("//a[text()='YouTube']")).click();
		        Thread.sleep(2000);

		        driver.findElement(By.xpath("//a[text()='Google+']")).click();
		        Thread.sleep(2000);


		        Set<String> allHandles = driver.getWindowHandles();

		        for (String handle : allHandles) {

		            driver.switchTo().window(handle);
		            String currentUrl = driver.getCurrentUrl();

		            
		            if (currentUrl.contains("google")) {
		                driver.findElement(By.name("q")).sendKeys("Tech Blogger"+ Keys.ENTER );
		                
		                
		            }

		            
		            else if (currentUrl.contains("youtube")) {
		                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		                WebElement search = wait.until(ExpectedConditions.elementToBeClickable(By.name("search_query")));
		                driver.findElement(By.name("search_query"));
		                search.sendKeys("Travel Blogger" + Keys.ENTER);
		            }

		            
		            else if (currentUrl.contains("x.com")) {
		                driver.findElement(By.xpath("//span[text()='Create account']")).click();

		                
		                driver.findElement(By.name("name")).sendKeys("Revati Gadve");
		                driver.findElement(By.name("email")).sendKeys("revatigadve356@gmail.com");
		            }

		            
		            else if (currentUrl.contains("facebook")) {
		                driver.findElement(By.name("email")).sendKeys("revatigadve356@gmail.com");
		                driver.findElement(By.name("pass")).sendKeys("Revati@123");
		            }
		        }

		        
		        driver.switchTo().window(parentHandle);

		        
		        WebElement demoIcon = driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']"));
		        File src = demoIcon.getScreenshotAs(OutputType.FILE);
		        File dest = new File("./demoicon.png");
		       
				FileUtils(src, dest);

		       
		        driver.quit();
		    }

		  private static void FileUtils(File src, File dest) {
			// TODO Auto-generated method stub
			
		  }
		}

	
		  
		       
		        