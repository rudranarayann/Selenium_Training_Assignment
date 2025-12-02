package assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformActionInVTiger {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.vtiger.com/contact-us/");
		
		Actions action=new Actions(driver);
		action.moveByOffset(807, 27).perform();
		Thread.sleep(3000);
		
		WebElement contact = driver.findElement(By.linkText("Contact Us"));
		
		action.click(contact).perform();
		Thread.sleep(3000);
		
		 String captureNumber = driver.findElement(By.xpath("//p[contains(text(),'+91 9243602352')]")).getText();
		
		System.out.println(captureNumber);
		Thread.sleep(3000);
		driver.quit();
		
		

	}

}
