package cars;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLearnbreeza {

	@Test(groups = "smoke")
	public void breeza() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.marutisuzuki.com/");
		Reporter.log("Breeza got Lunched", true);

		driver.quit();
	}
}
