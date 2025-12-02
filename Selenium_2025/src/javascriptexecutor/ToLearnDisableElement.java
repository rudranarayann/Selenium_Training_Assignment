package javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLearnDisableElement {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.oracle.com/java/technologies/downloads/#java17-windows");

		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions act = new Actions(driver);

		js.executeScript("window.scrollTo(0,800)");

		WebElement link = driver.findElement(By.linkText("jdk-17.0.17_windows-x64_bin.zip"));
//		WebElement checkBox = driver.findElement(By.xpath("//input[@class='active']"));
		act.click(link).perform();

		WebElement disable = driver.findElement(By.linkText("Download jdk-17.0.17_windows-x64_bin.zip"));

		Thread.sleep(3000);
		js.executeScript("arguments[0].click()", disable);

//		
//		
//		
//		Thread.sleep(3000);
//		act.click(checkBox).perform();

		Thread.sleep(3000);
		driver.quit();

	}

}
