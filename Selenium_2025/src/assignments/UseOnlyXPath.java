package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class UseOnlyXPath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		
		driver.findElement(By.linkText("Register")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@name='Gender']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='FirstName']")).sendKeys("Subha");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='LastName']")).sendKeys("Darshini");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='Email']")).sendKeys("subhu123@gmail.com");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='Password']")).sendKeys("subhu@123");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='ConfirmPassword']")).sendKeys("subhu@123");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='register-button']")).click();
		Thread.sleep(3000);
		driver.quit();

	}

}
