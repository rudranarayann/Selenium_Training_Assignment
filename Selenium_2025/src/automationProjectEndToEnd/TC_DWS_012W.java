package automationProjectEndToEnd;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_012W {

	String expectedResult = "Wishlist";

	@Test
	public void toNavigateWishList() {
		final String expectedLoginTitle = "Demo Web Shop. Login";
		final String expectedWishlistHeading = "Wishlist";

		WebDriver driver = new ChromeDriver();
		try {
			driver.get("https://demowebshop.tricentis.com/");
			Reporter.log("Browser launched successfully", true);

			// Navigate to Login
			driver.findElement(By.linkText("Log in")).click();
			Assert.assertEquals(driver.getTitle(), expectedLoginTitle, "Login page title mismatch");
			Reporter.log("Login page loaded successfully", true);

			// Perform login
			driver.findElement(By.id("Email")).sendKeys("your_email@example.com");
			driver.findElement(By.id("Password")).sendKeys("your_password");
			driver.findElement(By.xpath("//input[@value='Log in']")).click();
			Reporter.log("Logged in successfully", true);

			// Click on Wishlist
			WebElement wishlistLink = driver.findElement(By.xpath("//span[text()='Wishlist']"));
			wishlistLink.click();

			// Wait for Wishlist page
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement heading = wait.until(
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Wishlist')]")));

			String actualHeading = heading.getText().trim();
			Assert.assertTrue(actualHeading.contains(expectedWishlistHeading),
					"Expected heading to contain '" + expectedWishlistHeading + "' but got: '" + actualHeading + "'");
			Reporter.log("Wishlist page validated successfully", true);

		} finally {
			driver.quit();
			Reporter.log("Browser closed", true);
		}
	}

}
