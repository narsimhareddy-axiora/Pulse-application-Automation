package Axiora;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExistingSurveys {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.axiorapulse.com/login");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@placeholder='you@company.com']")).sendKeys("narsimhareddy688@gmail.com");
       driver.findElement(By.xpath("//input[@placeholder='••••••••']")).sendKeys("Axiora@688");
       driver.findElement(By.xpath("//button[@type='submit']")).click();
       Thread.sleep(3000);
       driver.findElement(By.xpath("//a[normalize-space()='Surveys']")).click();
       driver.findElement(By.xpath("//body/div[@id='root']/div/main/div/div/div[3]/div[2]/div[1]/div[2]/button[1]")).click();
       driver.findElement(By.xpath("//button[normalize-space()='Analytics']")).click();
       driver.findElement(By.xpath("//button[normalize-space()='Drop-off']")).click();
       driver.findElement(By.xpath("//button[normalize-space()='Questions']")).click();
       driver.findElement(By.xpath("//button[normalize-space()='Text Insights']")).click();
       driver.findElement(By.xpath("//button[normalize-space()='Feedback']")).click();
       driver.findElement(By.xpath("//button[contains(text(),'✦ AI Insights')]")).click();
       driver.findElement(By.xpath("//button[normalize-space()='CSV']")).click();
       driver.findElement(By.xpath("//button[normalize-space()='PDF']")).click();
        
       

	}

}
