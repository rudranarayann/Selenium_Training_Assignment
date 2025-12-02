package iframe;

import java.net.http.WebSocket;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnSwitchBackFrame {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.rediff.com/");
		
		driver.switchTo().frame(0);
		
		driver.findElement(By.id("query")).sendKeys("ramond");
		
//		driver.switchTo().parentFrame();//move the control parent frame 
		driver.switchTo().defaultContent();//move the control main page
		
		
		driver.findElement(By.linkText("Rediffmail")).click();
		
		Thread.sleep(3000);
		driver.quit();

	}

}
