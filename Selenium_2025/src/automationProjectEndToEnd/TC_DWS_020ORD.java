package automationProjectEndToEnd;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_020ORD {

	String order = "My account - Orders";

	@Test
	public void ordered() {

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
		Reporter.log("Click on orders", true);
		driver.findElement(By.linkText("Orders")).click();
		String my = driver.findElement(By.xpath("//h1[text()='My account - Orders']")).getText();
		Assert.assertEquals(my, order);
		Reporter.log("My aaccounts  oder page got opend", true);

		driver.quit();
	}
}
