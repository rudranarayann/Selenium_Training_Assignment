package assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffAutomate {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.rediff.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
//		driver.switchTo().frame(0);
		
		WebElement frame = driver.findElement(By.xpath("//iframe[@id='moneyiframe']"));
		
		driver.switchTo().frame(frame);
		
		driver.findElement(By.id("query")).sendKeys("remond");
		Thread.sleep(3000);
		
//		driver.findElement(By.xpath("//input[@type='submit' and @class='getqbtn']")).click();
		
		driver.switchTo().parentFrame();
		
		driver.findElement(By.linkText("Rediffmail")).click();
		
		Thread.sleep(3000);
		
		driver.quit();

	}

}
