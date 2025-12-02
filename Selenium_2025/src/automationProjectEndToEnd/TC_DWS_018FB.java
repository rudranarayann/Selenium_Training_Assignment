package automationProjectEndToEnd;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.beust.jcommander.internal.Nullable;

public class TC_DWS_018FB {

	String crom = "https://www.facebook.com/nopCommerce";

	@Test
	public void google() {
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

		Reporter.log("Click on face", true);
		driver.findElement(By.linkText("Facebook")).click();
		String parent = driver.getWindowHandle();
		Set<String> allids = driver.getWindowHandles();
		allids.remove(parent);
		driver.switchTo().window("");

		String url = driver.getCurrentUrl();
		Assert.assertEquals(url, crom);
		Reporter.log("Face book page got opend", true);

		driver.quit();

	}
}
