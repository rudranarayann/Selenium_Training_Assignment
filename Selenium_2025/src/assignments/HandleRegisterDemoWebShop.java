package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleRegisterDemoWebShop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();;
		Thread.sleep(3000);
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		
		driver.findElement(By.linkText("Register")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.name("Gender")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.name("FirstName")).sendKeys("Rudranarayan");
		Thread.sleep(3000);
		
		driver.findElement(By.name("LastName")).sendKeys("Nayak");
		Thread.sleep(3000);
		
		driver.findElement(By.name("Email")).sendKeys("rudranarayann00@gmail.com");
		Thread.sleep(3000);
		
		driver.findElement(By.name("Password")).sendKeys("rudranarayann00@gmail.com");
		Thread.sleep(3000);
		
		driver.findElement(By.name("ConfirmPassword")).sendKeys("rudranarayann00@gmail.com");
		Thread.sleep(3000);
		
		driver.findElement(By.id("register-button")).click();
		Thread.sleep(3000);
		
		driver.quit();
		
		
		
		
		
	}

}
