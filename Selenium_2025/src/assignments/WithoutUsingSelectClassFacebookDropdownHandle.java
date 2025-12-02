package assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WithoutUsingSelectClassFacebookDropdownHandle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/r.php?locale=en_GB");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//select[@id='day']/../..//option[text()='4']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//select[@id='month']/../..//option[text()='Nov']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//select[@id='year']/../..//option[text()='2002']")).click();
		Thread.sleep(3000);
		
		driver.quit();

	}

}
