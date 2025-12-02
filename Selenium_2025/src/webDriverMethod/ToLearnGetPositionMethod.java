package webDriverMethod;

import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetPositionMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		Point getPos = driver.manage().window().getPosition();
		
		System.out.println(getPos);
		
		System.out.println(getPos.getX());
		System.out.println(getPos.getY());
		
		Thread.sleep(4000);
		
		driver.quit();

	}

}
