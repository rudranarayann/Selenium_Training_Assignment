package popuopHandle;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnHiddenDivision {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("https://www.makemytrip.com/");

		driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();

		driver.findElement(By.xpath("//span[text()='Departure']")).click();
		Thread.sleep(5000);

		for (;;) {
			try {
				driver.findElement(By.xpath("//div[text()='April 2026']/../..//p[text()='1']")).click();
				break;
			} catch (Exception e) {
				driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
			}

		}

	}
	
	

}
