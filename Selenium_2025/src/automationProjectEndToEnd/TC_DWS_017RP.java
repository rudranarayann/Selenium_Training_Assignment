package automationProjectEndToEnd;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_017RP {

	String cart = "Shopping cart";

	@Test
	public void books() {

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
		Reporter.log("click on Books", true);
		driver.findElement(By.partialLinkText("Books")).click();
		driver.findElement(By.xpath(
				"//img[@src='https://demowebshop.tricentis.com/content/images/thumbs/0000130_computing-and-internet_125.jpeg']"))
				.click();
		Reporter.log("click on add to cart  button ", true);
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		Reporter.log("click shooping cart ", true);
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		driver.findElement(By.name("removefromcart")).click();
		Reporter.log("Click on updatecart", true);
		driver.findElement(By.name("updatecart")).click();
		String shopcart = driver.findElement(By.xpath("//h1[text()='Shopping cart']")).getText();
		Assert.assertEquals(shopcart, cart);
		Reporter.log("Your Shopping Cart is empty", true);

		driver.quit();

	}
}
