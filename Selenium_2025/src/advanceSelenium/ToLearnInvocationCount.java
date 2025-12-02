package advanceSelenium;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLearnInvocationCount {

	//invocation will be set how many time it will be executed 
	// the default value of invocation is 1
	//always keep below 5
	@Test(invocationCount = 2)
	public void cricbuzz() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.cricbuzz.com/");
		Reporter.log("Cricbuzz got loaded");
		Thread.sleep(3000);
		driver.quit();
	}

	@Test(invocationCount = 1)
	public void baskinrobbins() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://baskinrobbinsindia.com/");
		Reporter.log("Baskinrobbins got loaded");
		Thread.sleep(3000);
		driver.quit();
	}

	@Test(invocationCount = 3)
	public void amazon() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		Reporter.log("Amazon got loaded");
		Thread.sleep(3000);
		driver.quit();
	}
}
