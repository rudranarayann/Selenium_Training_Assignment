package advanceSelenium;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLearnTestNgPriority {

	//set the priority what will be executed 
	//default priority is 0 and the least is -1 and highest is 1
	@Test(priority = 1)
	public void cricbuzz() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.cricbuzz.com/");
		Reporter.log("Cricbuzz got loaded");
		Thread.sleep(3000);
		driver.quit();
	}
	
	@Test(priority = 3)
	public void baskinrobbins() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://baskinrobbinsindia.com/");
		Reporter.log("Baskinrobbins got loaded");
		Thread.sleep(3000);
		driver.quit();
	}
	
	@Test(priority = 2)
	public void amazon() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		Reporter.log("Amazon got loaded");
		Thread.sleep(3000);
		driver.quit();
	}
	
}
