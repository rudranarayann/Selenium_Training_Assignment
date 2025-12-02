package assignments;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToHandleDream11 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.dream11.com/");
		
		WebElement element = driver.findElement(By.linkText("About"));
		
		Actions ref=new Actions(driver);
		
		ref.moveToElement(element).perform();
		Thread.sleep(3000);
		
		ref.click(element).perform();
		Thread.sleep(3000);
		
		String parentWindow = driver.getWindowHandle();
		Set<String> childWindow = driver.getWindowHandles();
		
		for(String window:childWindow) {
			if(!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}
		
		
		WebElement repository = driver.findElement(By.xpath("//a[contains(text(),'Dream Responsibly') and @target='_blank']"));
		
		ref.click(repository).perform();
		Thread.sleep(9000);
		
		driver.quit();

	}

}
