package Axiora;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AISurvey {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://axiora-pulse-frontend-alb-qa-486397183.ap-south-1.elb.amazonaws.com/login");
		driver.findElement(By.xpath("//input[@placeholder='you@company.com']")).sendKeys("nikhitha.r@axioraglobalsolutions.com");
		driver.findElement(By.xpath("//input[@placeholder='••••••••']")).sendKeys("Atikin@28");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement newSurveyBtn = driver.findElement(By.xpath("//a[normalize-space()='+ New Survey']"));
		newSurveyBtn.click();
		
		 WebElement textarea = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("textarea")));
		   
	     textarea.sendKeys("What is Hyderabad");
	    		    
	  WebElement btn = driver.findElement( By.xpath("//button[contains(.,'Generate Title')]"));  		   
	  JavascriptExecutor js = (JavascriptExecutor) driver;
	  js.executeScript("arguments[0].click();", btn);
   WebElement btn1 = driver.findElement(By.xpath("//button[contains(.,'Generate Title')]"));
   WebElement publishBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[contains(text(),'Publish')]]")));
	js.executeScript("arguments[0].scrollIntoView({block:'center'});", publishBtn);
	Thread.sleep(2000);
	js.executeScript("arguments[0].click();", publishBtn);		  
			  
	  
	 
				 
			     
				 
		
	}

}
