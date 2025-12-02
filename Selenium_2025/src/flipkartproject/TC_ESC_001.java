package flipkartproject;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TC_ESC_001 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.get("https://www.flipkart.com/");
		
		WebElement searchBar = driver.findElement(By.name("q"));
		searchBar.click();
		
		searchBar.sendKeys("Bluetooth Speakers");
		

		WebElement searchBtn = driver.findElement(By.xpath("//button[@title='Search for Products, Brands and More']"));
		searchBtn.click();

		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement brand = driver.findElement(By.xpath("//div[text()='Brand']"));

		js.executeScript("arguments[0].scrollIntoView(true);", brand);
		
		js.executeScript("arguments[0].click();", brand);
		

		WebElement boAt = driver.findElement(By.xpath("//div[text()='boAt']"));
		js.executeScript("arguments[0].click();", boAt);

		WebElement ratingFilter = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//div[text()='Customer Ratings']/following::div[contains(text(),'4★ & above')]")
		));

		// Scroll into view first
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", ratingFilter);
	

		// Click using JS (bypasses overlays)
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", ratingFilter);

		

		WebElement sortLow = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'Price -- Low to High')]")));
		sortLow.click();

		driver.findElement(By.xpath("(//img[@alt='boAt Stone 190 Pro w/ 12 HRS Playback, TWS Feature & IPX6 Splash Resistance 5 W Bluetooth Speaker'])[1]")).click();

		String parentWindow = driver.getWindowHandle();
		Set<String> childWindow = driver.getWindowHandles();

		for (String window : childWindow) {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
			}
		}
		
		WebElement availability = driver.findElement(By.xpath("//div[text()='Available offers']"));
		
		List<WebElement> offerList = driver.findElements(By.xpath("//div[text()='Available offers']/following::li"));
		
		
		
		Thread.sleep(3000);
		driver.quit();

	}

}
