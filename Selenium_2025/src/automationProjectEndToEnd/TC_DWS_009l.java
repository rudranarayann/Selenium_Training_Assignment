package automationProjectEndToEnd;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_009l {

	@Test
	public void toNavigateLogIn() {
		String expectedLoginLink = "Demo Web Shop. Login";
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		Reporter.log("Browser got lunched Sucessfully:",true);
		driver.findElement(By.linkText("Log in")).click();
		String actualLoginLink = driver.getTitle();
		if (expectedLoginLink.equals(actualLoginLink)) {
			Reporter.log("Login page got loaded sucessfully", true);
		} else {
			Reporter.log("Login page failed", true);
		}
		driver.findElement(By.id("Email")).sendKeys("sethichinmay2003@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Chiku@123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		driver.quit();
	}
}
