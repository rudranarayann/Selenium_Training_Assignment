package automationProjectEndToEnd;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BasedClass {

	WebDriver driver;

	String expectedDemopg = "Demo Web Shop";
	String expectedLoginLink = "Demo Web Shop. Login";

	@BeforeClass
	public void toLunchBrowser() {
		driver = new ChromeDriver();
		Reporter.log("Browser got lunched: ");
		driver.manage().window().maximize();
		Reporter.log("Browser got Maximize: ");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@BeforeMethod
	public void toNavigateAndLogedIn() {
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

	}

	@AfterMethod
	public void toLogOut() {
		driver.findElement(By.linkText("Log out")).click();
		Reporter.log("Demo webShop got LogOut", true);

	}

	@AfterClass
	public void toCloseBrowser() {
		driver.quit();
		Reporter.log("Close the browser", true);
	}

}
