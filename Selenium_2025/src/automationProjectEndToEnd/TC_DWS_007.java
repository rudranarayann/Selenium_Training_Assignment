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

public class TC_DWS_007 extends BasedClass {

	String expectedResult = "Gift Cards";

	@Test
	public void toNavigateGiftCard() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Navigate to Gift Cards
		wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Gift Cards"))).click();
		String actualResult = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Gift Cards']"))).getText()
				.trim();
		Assert.assertEquals(actualResult, expectedResult, "Gift Cards Page not loaded correctly");
		Reporter.log("Gift Cards page loaded successfully", true);

		// Sort and view options
		new Select(wait.until(ExpectedConditions.elementToBeClickable(By.id("products-orderby"))))
				.selectByVisibleText("Name: Z to A");
		new Select(wait.until(ExpectedConditions.elementToBeClickable(By.id("products-pagesize"))))
				.selectByVisibleText("12");
		new Select(wait.until(ExpectedConditions.elementToBeClickable(By.id("products-viewmode"))))
				.selectByVisibleText("List");

		// Add gift card to cart
		WebElement addProduct = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@data-productid='1']//input[@value='Add to cart']")));
		js.executeScript("arguments[0].scrollIntoView(true);", addProduct);
		addProduct.click();

		// Fill gift card details
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("giftcard_1_RecipientName"))).sendKeys("User");
		driver.findElement(By.id("giftcard_1_RecipientEmail")).sendKeys("user@example.com");
		driver.findElement(By.id("giftcard_1_Message")).sendKeys("Welcome and HI");

		WebElement addToCart = driver.findElement(By.id("add-to-cart-button-1"));
		js.executeScript("arguments[0].scrollIntoView(true);", addToCart);
		addToCart.click();

		// Navigate to Shopping Cart
		WebElement shopCart = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Shopping cart']")));
		js.executeScript("arguments[0].scrollIntoView(true);", shopCart);
		shopCart.click();

		// Wait for cart page to load
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Shopping cart']")));

		// Accept terms and proceed to checkout
		WebElement termCond = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("termsofservice")));
		js.executeScript("arguments[0].scrollIntoView(true);", termCond);
		wait.until(ExpectedConditions.elementToBeClickable(termCond)).click();

		driver.findElement(By.id("checkout")).click();

		// Billing address step
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@id='billing-buttons-container']//input[@value='Continue']")))
				.click();

		// Shipping address step (optional for virtual products)
		try {
			WebElement shippingContinue = wait.until(ExpectedConditions.presenceOfElementLocated(
					By.xpath("//div[@id='shipping-buttons-container']//input[@value='Continue']")));
			if (shippingContinue.isDisplayed() && shippingContinue.isEnabled()) {
				shippingContinue.click();
				Reporter.log("Shipping step completed", true);
			}
		} catch (Exception e) {
			Reporter.log("Shipping step skipped (likely virtual product)", true);
		}

		// Shipping method (optional)
		try {
			WebElement shippingOption = wait
					.until(ExpectedConditions.presenceOfElementLocated(By.id("shippingoption_1")));
			if (shippingOption.isDisplayed()) {
				shippingOption.click();
				wait.until(ExpectedConditions.elementToBeClickable(
						By.xpath("//div[@id='shipping-method-buttons-container']//input[@value='Continue']"))).click();
				Reporter.log("Shipping method selected", true);
			}
		} catch (Exception e) {
			Reporter.log("Shipping method step skipped", true);
		}

		// Payment method
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Payments.CashOnDelivery']")))
				.click();
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[@id='payment-method-buttons-container']//input[@value='Continue']"))).click();

		// Payment info
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[@id='payment-info-buttons-container']//input[@value='Continue']"))).click();

		// Confirm order
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[@id='confirm-order-buttons-container']//input[@value='Confirm']"))).click();

		Reporter.log("Order placed successfully", true);
	}
}
