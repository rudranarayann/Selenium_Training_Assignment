package cars;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLunchBMW {

	@Test(groups = "integration")
	public void bmw() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.bmw.in/en/index.html");
		Reporter.log("BMW got Lunched",true);
		
		driver.quit();
	}
}
