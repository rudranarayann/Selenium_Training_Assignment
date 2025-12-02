package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChecInstaBtnEnabledOrNotUsingBooleanMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.get("https://www.instagram.com/?flo=true");
		Thread.sleep(3000);
		
		driver.findElement(By.name("username")).sendKeys("admin@1234567890");
		Thread.sleep(3000);
		driver.findElement(By.name("password")).sendKeys("123456");
		WebElement btn = driver.findElement(By.xpath("//button[@type='submit']"));
		System.out.println(btn.isEnabled());
		Thread.sleep(3000);
		
		driver.quit();

	}

}
