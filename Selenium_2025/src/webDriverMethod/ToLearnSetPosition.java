package webDriverMethod;

import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnSetPosition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
//		driver.manage().window().setPosition(new Point(200,300));
		
		Point posSet=new Point(200,100);
		System.out.println(posSet.getX());
		System.out.println(posSet.getY());

	}

}
