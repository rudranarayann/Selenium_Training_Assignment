package assignments;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaskinRobbinsAppHandle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://baskinrobbinsindia.com/?gad_source=1&gad_campaignid=22554434632&gbraid=0AAAAA_fs1NOmK5NITbtngUCDwd2NnHKgM&gclid=Cj0KCQjwxL7GBhDXARIsAGOcmIPMpJPY7bt8eOljTsQ9ojNGc46l_572vrLU2mBBWzMYkJfU0V9kXtAaAm6JEALw_wcB");
		Dimension getSize=driver.manage().window().getSize();
		
		System.out.println(getSize);
		
		Point getPos=driver.manage().window().getPosition();
		
		System.out.println(getPos);
		
		driver.quit();
	}

}
