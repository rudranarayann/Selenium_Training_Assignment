package cars;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TolunchedAudi {

	@Test(groups = "system")
	public void audi() {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://auditestdrive.in/");
		Reporter.log("Audi got Lunched",true);
		
		driver.quit();
	}
}
