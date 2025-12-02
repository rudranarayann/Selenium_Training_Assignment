package javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearningWindowScrolling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//
//		driver.get("https://www.selenium.dev/");
//
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//
//		// To use ScrollBy Method
////		js.executeScript("window.scrollBy(0,1000)");
////		Thread.sleep(3000);
////		js.executeScript("window.scrollBy(0,1000)");
//
//		// To use ScrollTo method
//
//		js.executeScript("window.scrollTo(0,1000)");
//		Thread.sleep(3000);
//		js.executeScript("window.scrollTo(0,2000)");
//
//		Thread.sleep(3000);
//		driver.quit();
		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.get("http://worldometers.info/geography/flags-of-the-world/");
		
		WebElement indiaFlag = driver.findElement(By.xpath("//img[@alt='India']"));
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].scrollIntoView(true)", indiaFlag);
		
		
		
		
		
		Thread.sleep(3000);
		driver.quit();
		
		
		
		
		

	}

}
