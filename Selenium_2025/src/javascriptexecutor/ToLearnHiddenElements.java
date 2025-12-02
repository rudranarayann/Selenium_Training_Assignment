package javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnHiddenElements {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		WebElement hiddenEle = driver.findElement(By.id("custom_gender"));
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		
		//To learn Hidden element method 
		js.executeScript("arguments[0].value='No need to assign'", hiddenEle);
		
		Thread.sleep(8000);
		driver.quit();

	}

}
