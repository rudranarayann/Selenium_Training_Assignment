package locator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnTagName {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(3000);

		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		
		List<WebElement> images = driver.findElements(By.tagName("img"));
		System.out.println(images);
		System.out.println(images.size());
		
		Thread.sleep(3000);
		driver.quit();
	}

}
