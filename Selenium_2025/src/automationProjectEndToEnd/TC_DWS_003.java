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

public class TC_DWS_003 extends BasedClass{

	 String  expectedResult="Electronics";
	
	@Test
	public void toNavigateElectronics() {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.findElement(By.partialLinkText("Electronics")).click();
		String actualResult = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Electronics']"))).getText();
		Assert.assertEquals(expectedResult, actualResult, "Electronics Page not loaded correctly");
		Reporter.log("Electronics page got load sucess fully");

		driver.findElement(By.partialLinkText("Cell phones")).click();

		new Select(wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("products-orderby")))))
				.selectByVisibleText("Name: Z to A");
		new Select(wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("products-pagesize")))))
				.selectByVisibleText("12");
		new Select(wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("products-viewmode")))))
				.selectByVisibleText("List");
		
		WebElement addToCart = driver
				.findElement(By.xpath("//div[@data-productid='43']//input[@value='Add to cart']"));
		
		js.executeScript("arguments[0].scrollIntoView(true)", addToCart);

		
		addToCart.click();

		WebElement shopCart = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Shopping cart']")));
		js.executeScript("arguments[0].scrollIntoView(true);", shopCart);
		shopCart.click();

		// Accept terms and proceed to checkout
		WebElement termCond = wait.until(ExpectedConditions.elementToBeClickable(By.name("termsofservice")));
		js.executeScript("arguments[0].scrollIntoView(true);", termCond);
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
