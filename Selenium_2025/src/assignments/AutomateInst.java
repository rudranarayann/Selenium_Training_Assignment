package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomateInst {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.get("https://www.instagram.com/?flo=true");
		Thread.sleep(3000);
		
		driver.findElement(By.name("username")).sendKeys("rudranarayann00@gmail.com");
		Thread.sleep(3000);
		
		driver.findElement(By.name("password")).sendKeys("rudra@123");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		
		//https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
		
	}

}
