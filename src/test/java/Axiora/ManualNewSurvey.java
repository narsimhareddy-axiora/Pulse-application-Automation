package Axiora;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ManualNewSurvey {
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://axiora-pulse-frontend-alb-qa-486397183.ap-south-1.elb.amazonaws.com/login");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@placeholder='you@company.com']")).sendKeys("nikhitha.r@axioraglobalsolutions.com");
		driver.findElement(By.xpath("//input[@placeholder='••••••••']")).sendKeys("Atikin@28");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[normalize-space()='+ New Survey']")).click();
		Thread.sleep(3000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				 
		
		 
		WebElement surveyTitle = driver.findElement(By.xpath("//input[@placeholder='e.g. Q3 Customer Satisfaction Study']"));
				
		surveyTitle.sendKeys("Customer Feedback Survey");
				 
		WebElement descriptionBox = driver.findElement(By.xpath("//textarea[@placeholder=\"What's this research about?\"]"));
						 
		descriptionBox.sendKeys("This survey is about customer satisfaction and feedback.");
		 
		WebElement landingScreenBox = driver.findElement(By.xpath("//textarea[@placeholder='Shown on the landing screen before Q1']"));
				 
		landingScreenBox.sendKeys("Welcome to our survey. Your feedback helps us improve.");
		WebElement thankYouBox = driver.findElement(By.xpath("//textarea[@placeholder='Shown after submission']"));		
		thankYouBox.clear();
		thankYouBox.sendKeys("Thank you for participating in our survey!");
		 		 
		WebElement dateTimeField = driver.findElement(By.xpath("//input[@type='datetime-local']"));
				 
		dateTimeField.clear();
		dateTimeField.sendKeys("2026-06-19T06:17");
		 		 		 
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		 
		WebElement questionsTab = wait2.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[contains(.,'Questions')]")));
				 
		JavascriptExecutor js = (JavascriptExecutor) driver;
		 
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", questionsTab);
		js.executeScript("arguments[0].click();", questionsTab);
		 
		WebElement questionField = driver.findElement(
		By.xpath("//input[contains(@placeholder,'Type your question')]"));
		 
		questionField.sendKeys("What is your feedback about our service?");
		 
				
		WebElement helperTextField = driver.findElement(
		By.xpath("//input[contains(@placeholder,'Description or helper text')]"));
		 
		helperTextField.sendKeys("Thank you.");
		
		WebElement addQuestionBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(.,'Add Question')]")));         
	     
		// Scroll to button
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", addQuestionBtn);
		
		Thread.sleep(2000);

		// Click button
		js.executeScript("arguments[0].click();", addQuestionBtn);
		WebElement questionField1 = wait.until( ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[contains(@placeholder,'Type your question')])[2]")));		                
		questionField1.sendKeys("How likely are you to recommend us to a friend?");
		WebElement helperTextField1 = driver.findElement(By.xpath("(//input[contains(@placeholder,'Description or helper text')])[2]"));
		helperTextField1.sendKeys("Please rate on a scale of 1 to 10, where 1 is 'Not likely at all' and 10 is 'Extremely likely'.");
		WebElement addQuestionBtn1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(.,'Add Question')]")));         
	     
		// Scroll to button
		JavascriptExecutor js2 = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", addQuestionBtn);
		
		Thread.sleep(2000);

		// Click button
		js.executeScript("arguments[0].click();", addQuestionBtn);
		WebElement questionField2 = wait.until( ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[contains(@placeholder,'Type your question')])[3]")));
		questionField2.sendKeys("What can we do to improve our service?");
		WebElement helperTextField2 = driver.findElement(By.xpath("(//input[contains(@placeholder,'Description or helper text')])[3]"));
		helperTextField2.sendKeys("Your suggestions are valuable to us. Please share any ideas you have for improvement.");
		WebElement publishBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[contains(text(),'Publish')]]")));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", publishBtn);
		Thread.sleep(2000);
		js.executeScript("arguments[0].click();", publishBtn);
		
		
		
	
	
	
	
	}

	
	
	
}
