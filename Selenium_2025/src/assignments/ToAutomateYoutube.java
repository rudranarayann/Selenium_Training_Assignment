package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToAutomateYoutube {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		driver.get("https://www.youtube.com/");
		Thread.sleep(3000);
		
		driver.findElement(By.name("search_query")).sendKeys("feelings puspa 2");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//button[@aria-label='Search' and @title='Search']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//yt-formatted-string[contains(text(),'PEELINGS (Telugu Lyrical Video) ')]")).click();
		Thread.sleep(80000);
		
		driver.quit();

	}

}
