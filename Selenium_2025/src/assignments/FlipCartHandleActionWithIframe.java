package assignments;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class FlipCartHandleActionWithIframe {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);

		driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']")).click();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']")).sendKeys("Iphone");
		Thread.sleep(3000);

		driver.findElement(By.xpath("//button[@aria-label='Search for Products, Brands and More']")).click();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//div[@class='KzDlHZ']")).click();

		Set<String> storeSecId = driver.getWindowHandles();
		String parentWindow = driver.getWindowHandle();

		for (String window : storeSecId) {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}

		TakesScreenshot ts = (TakesScreenshot) driver;
		Thread.sleep(3000);

		File temp = ts.getScreenshotAs(OutputType.FILE);

		File src = new File("./errorShot1/flipcartIphone.png");

		FileHandler.copy(temp, src);

		System.out.println("Screen Shot capture sucessfully : " + src.getAbsolutePath());
		Thread.sleep(3000);

		driver.quit();
	}

}
