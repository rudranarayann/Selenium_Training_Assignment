package automationProjectEndToEnd;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_016BS {

	String bac = "My account - Back in stock subscriptions";

	@Test
	public void back() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/ ");
		Reporter.log("Browser got lunched: ");
		driver.manage().window().maximize();
		Reporter.log("Browser got Maximize: ");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("sethichinmay2003@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Chiku@123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();

		Reporter.log("click on add address", true);
		driver.findElement(By.linkText("Addresses")).click();
		Reporter.log("Click on Dowload The products", true);
		driver.findElement(By.linkText("Back in stock subscriptions")).click();
		String backi = driver.findElement(By.xpath("//h1[text()='My account - Back in stock subscriptions']"))
				.getText();

		Assert.assertEquals(backi, bac);
		Reporter.log(
				"You are not currently subscribed to any Back In Stock notification lists  message should be diaplayed",
				true);
		driver.quit();

	}
}
