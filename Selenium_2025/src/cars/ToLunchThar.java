package cars;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLunchThar {

	@Test(groups = "aceptance")
	public void thar() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.carwale.com/mahindra-cars/thar/");
		Reporter.log("Thar got Lunched", true);

		driver.quit();
	}
}
