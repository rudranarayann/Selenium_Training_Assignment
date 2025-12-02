package action;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ToLearnClickMethod {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Thread.sleep(3000);
		
		Actions action=new Actions(driver);
		
		WebElement leftClick = driver.findElement(By.partialLinkText("Selenium"));
		WebElement rightClick = driver.findElement(By.xpath("//span[text()='right click me']"));
		WebElement doubleClick = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		
		action.click(leftClick).perform();
		Thread.sleep(3000);
		
		action.click(leftClick).perform();
		Thread.sleep(3000);
		
		action.contextClick(rightClick).perform();
		Thread.sleep(3000);
		
		WebElement quit = driver.findElement(By.xpath("//span[text()='Quit']"));
		
		action.click(quit).perform();
		Thread.sleep(3000);
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		Thread.sleep(3000);
		
		action.doubleClick(doubleClick).perform();
		Thread.sleep(3000);
		
		Alert alert1 = driver.switchTo().alert();
		alert1.accept();
		Thread.sleep(3000);

		action.moveToElement(doubleClick).perform();
		Thread.sleep(3000);
		
		driver.quit();
		

	}

}
