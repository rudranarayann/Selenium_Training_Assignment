package automationProjectEndToEnd;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_014DL {

	String cart = "Shopping cart";

	@Test
	public void removing_allproducts() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/ ");
		Reporter.log("Browser got lunched: ");
		driver.manage().window().maximize();
		Reporter.log("Browser got Maximize: ");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Reporter.log("click on Books", true);
		driver.findElement(By.partialLinkText("Books")).click();
		driver.findElement(By.xpath(
				"//img[@src='https://demowebshop.tricentis.com/content/images/thumbs/0000130_computing-and-internet_125.jpeg']"))
				.click();
		Reporter.log("click on add to cart  button ", true);
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		Reporter.log("Click on Apparel & Shoes ", true);
		driver.findElement(By.partialLinkText("Apparel & Shoes")).click();

		driver.findElement(By.xpath(
				"//img[@src='https://demowebshop.tricentis.com/content/images/thumbs/0000018_50s-rockabilly-polka-dot-top-jr-plus-size_125.jpg']"))
				.click();
		Reporter.log("Click on art to cart button", true);
		driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]")).click();
		Reporter.log("click on shopping cart", true);
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		String shopcart = driver.findElement(By.xpath("//h1[text()='Shopping cart']")).getText();
		Assert.assertEquals(shopcart, cart);
		Reporter.log("Your Shopping Cart is empty", true);
		
		driver.quit();

	}
}
