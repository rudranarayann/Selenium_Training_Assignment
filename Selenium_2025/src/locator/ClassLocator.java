package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassLocator {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver =new ChromeDriver();
		Thread.sleep(3000);
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		
		driver.findElement(By.className("ico-login")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.className("email")).sendKeys("rudra@gmail.com");
		Thread.sleep(3000);
		
		
		driver.findElement(By.id("Password")).sendKeys("admin@123");
		Thread.sleep(3000);
		
		driver.findElement(By.id("RememberMe")).click();
		Thread.sleep(3000);
		
		
		driver.quit();
		
		

	}

}
