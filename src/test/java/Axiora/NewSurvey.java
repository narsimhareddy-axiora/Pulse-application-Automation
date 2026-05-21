package Axiora;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NewSurvey {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.get("http://axiora-pulse-frontend-alb-qa-486397183.ap-south-1.elb.amazonaws.com/login");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@placeholder='you@company.com']")).sendKeys("nikhitha.r@axioraglobalsolutions.com");
       driver.findElement(By.xpath("//input[@placeholder='••••••••']")).sendKeys("Atikin@28");
       driver.findElement(By.xpath("//button[@type='submit']")).click();
       Thread.sleep(3000);
       driver.findElement(By.xpath("//a[normalize-space()='+ New Survey']")).click();
       
	//       driver.findElement(By.xpath("//button[normalize-space()='Templates']")).click();
	//       driver.findElement(By.xpath("//div[@id='root']//div[3]//div[3]//button[1]")).click();
	//       driver.findElement(By.xpath("//span[normalize-space()='Publish']")).click();
	//       
       
       
       WebElement textarea = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("textarea")));
    		   
     textarea.sendKeys("What is Hyderabad");
    		    
  WebElement btn = driver.findElement( By.xpath("//button[contains(.,'Generate Title')]"));  		   
  JavascriptExecutor js = (JavascriptExecutor) driver;
  
  js.executeScript("arguments[0].click();", btn); 
    	       
    	                        
   	        WebElement publishBtn = driver.findElement(By.xpath("//button[.//span[contains(text(),'Publish')]]"));
    	        	  	        		 
 	        publishBtn.click();
    	        
    	        
       
       
       
       
       
       
       
       
//       
//       WebElement txtsurveyTitle = wait.until(ExpectedConditions.visibilityOfElementLocated( By.xpath("//textarea[@placeholder='e.g. I need a customer satisfaction survey for my new coffee shop. Ask about coffee quality, ambiance, and service.']")));
//               
//       txtsurveyTitle.sendKeys("WHAT IS HYderabad") ;
//       
//       WebElement AiGenerate = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Generate Title, Description & Questions']")));
//                                                                                                                           
//       AiGenerate.click();
//       
//       WebElement element = driver.findElement(By.id("sampleElement"));
//
//       
//       JavascriptExecutor js = (JavascriptExecutor) driver;
//
//       js.executeScript("arguments[0].scrollIntoView(true);", element);

	}

}
