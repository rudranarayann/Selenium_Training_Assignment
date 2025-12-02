package webelementsanditsmethod;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetLocationMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		Point pos = driver.findElement(By.xpath("//button[@name='login']")).getLocation();
		System.out.println(pos);
		System.out.println(pos.getX());
		System.out.println(pos.getY());
		Thread.sleep(3000);
		driver.quit();

	}

}
