package automationProjectEndToEnd;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_005 extends BasedClass {

	String expectedResult = "Digital downloads";

	@Test
	public void toNavigateDigitalDownload() {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// FIXED WAIT TIME
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.findElement(By.partialLinkText("Digital downloads")).click();

		String actualResult = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Digital downloads']")))
				.getText();

		Assert.assertEquals(expectedResult, actualResult,"Digital downloads page Failed");
		Reporter.log("Digital downloads page loaded successfully");

		// Dropdowns
		new Select(wait.until(ExpectedConditions.elementToBeClickable(By.id("products-orderby"))))
				.selectByVisibleText("Name: Z to A");

		new Select(wait.until(ExpectedConditions.elementToBeClickable(By.id("products-pagesize"))))
				.selectByVisibleText("12");

		new Select(wait.until(ExpectedConditions.elementToBeClickable(By.id("products-viewmode"))))
				.selectByVisibleText("List");

		// Add to cart
		WebElement addProduct = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@data-productid='53']//input[@value='Add to cart']")));
		js.executeScript("arguments[0].scrollIntoView(true)", addProduct);
		addProduct.click();

		// Shopping cart
		WebElement shopCart = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Shopping cart']")));
		js.executeScript("arguments[0].scrollIntoView(true)", shopCart);
		shopCart.click();

		// Accept terms
		WebElement termCond = wait.until(ExpectedConditions.elementToBeClickable(By.name("termsofservice")));
		termCond.click();

		driver.findElement(By.id("checkout")).click();

		// ==== CHECKOUT STEPS ====

		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@id='billing-buttons-container']//input[@value='Continue']")))
				.click();

		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@id='checkout-step-payment-method']//input[@value='Continue']")))
				.click();

		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@id='checkout-step-payment-info']//input[@value='Continue']")))
				.click();

		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@id='checkout-step-confirm-order']//input[@value='Confirm']")))
				.click();

		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[@class='page-body checkout-data']//input[@value='Continue']"))).click();

		

		Reporter.log("Order placed successfully", true);
	}
}
