package automationProjectEndToEnd;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import java.time.Duration;

public class TC_DWS_001 extends BasedClass {

	String expectedResult = "Books";

	@Test
	public void navigateBooks() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Navigate to Books page
		driver.findElement(By.partialLinkText("Books")).click();
		String actualResult = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Books']"))).getText();
		Assert.assertEquals(actualResult, expectedResult, "Books page did not load correctly");
		Reporter.log("Books page successfully loaded", true);

		// Sort, Display, View Mode
		new Select(wait.until(ExpectedConditions.elementToBeClickable(By.id("products-orderby")))).selectByIndex(1);
		new Select(wait.until(ExpectedConditions.elementToBeClickable(By.id("products-pagesize"))))
				.selectByVisibleText("12");
		new Select(wait.until(ExpectedConditions.elementToBeClickable(By.id("products-viewmode")))).selectByIndex(1);

		// Scroll to product and add to cart
		WebElement productImage = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//img[contains(@src,'health-book')]")));
		js.executeScript("arguments[0].scrollIntoView(true);", productImage);

		WebElement addToCart = productImage
				.findElement(By.xpath("./ancestor::div[@class='product-item']//input[@value='Add to cart']"));
		addToCart.click();

		// Go to Shopping Cart
		WebElement shopCart = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Shopping cart']")));
		js.executeScript("arguments[0].scrollIntoView(true)", shopCart);
		shopCart.click();

		// Accept terms and proceed to checkout
		WebElement termCond = wait.until(ExpectedConditions.elementToBeClickable(By.name("termsofservice")));
		js.executeScript("arguments[0].scrollIntoView(true)", termCond);
		termCond.click();

		driver.findElement(By.id("checkout")).click();

		// Checkout steps
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@id='billing-buttons-container']//input[@value='Continue']")))
				.click();
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@id='shipping-buttons-container']//input[@value='Continue']")))
				.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.id("shippingoption_1"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[@id='shipping-method-buttons-container']//input[@value='Continue']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Payments.CashOnDelivery']")))
				.click();
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[@id='payment-method-buttons-container']//input[@value='Continue']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[@id='payment-info-buttons-container']//input[@value='Continue']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[@id='confirm-order-buttons-container']//input[@value='Confirm']"))).click();

		Reporter.log("Order placed successfully", true);
	}
}
