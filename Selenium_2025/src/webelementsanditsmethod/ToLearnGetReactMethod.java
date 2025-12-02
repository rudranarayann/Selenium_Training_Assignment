package webelementsanditsmethod;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetReactMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		driver.get("https://www.facebook.com/");
		
		Thread.sleep(3000);
		
		Rectangle react = driver.findElement(By.name("login")).getRect();
		
		System.out.println(react);
		System.out.println(react.getHeight());
		System.out.println(react.getWidth());
		System.out.println(react.getX());
		System.out.println(react.getY());
		System.out.println(react.getDimension());
		System.out.println(react.getPoint());
		Thread.sleep(3000);
		driver.quit();

	}

}
