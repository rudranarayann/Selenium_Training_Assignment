package automationProjectEndToEnd;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_019CONT {

	String ts = "Contact Us";

	@Test
	public void contact() {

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

		Reporter.log("Click on contact us");
		driver.findElement(By.linkText("Contact us")).click();
		Reporter.log("Enter your quri answer click on subumit button");
		driver.findElement(By.id("Enquiry")).sendKeys("It is very bad");
		driver.findElement(By.name("send-email")).click();
		String conta = driver.findElement(By.xpath("//h1[text()='Contact Us']")).getText();
		Assert.assertEquals(ts, conta);
		Reporter.log("Your enquiry has been successfully sent to the store owner.", true);

		driver.quit();
	}

}
