package iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleIframe {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.rediff.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//To handle frame using index
//		driver.switchTo().frame(0);
		
		//To handle frame by using id or name
//		driver.switchTo().frame("moneyiframe");
		
		//To handle frame using Webelements
		WebElement iframe = driver.findElement(By.xpath("//iframe[@id='moneyiframe']"));
		
		driver.switchTo().frame(iframe);
		
		
		
		driver.findElement(By.id("query")).sendKeys("remond");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@type='submit' and @class='getqbtn']")).click();
		
		Thread.sleep(8000);
		
		driver.quit();

	}

}
