package assignments;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FaceBookAllignmentTextField {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		Point loc = driver.findElement(By.xpath("//input[@type='text']")).getLocation();
		
		Point loc2 = driver.findElement(By.id("pass")).getLocation();
		
		int lc1 = loc.getX();
		
		int lc2 = loc2.getX();
		System.out.println(lc1);
		System.out.println(lc2);
		
		
		if(lc1==lc2) {
			System.out.println("Allignment is correct ");
		}
		else {
			System.out.println("Allignment is not correct :");
		}
		Thread.sleep(3000);
		
		driver.quit();

	}

}
