package webDriverMethod;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnNavigateMethod {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		//Using to(String url)
//		driver.navigate().to("https://baskinrobbinsindia.com/?gad_source=1&gad_campaignid=22554434632&gbraid=0AAAAA_fs1NOPv7X7pvYMY7oFKYEfrvwa3&gclid=Cj0KCQjw58PGBhCkARIsADbDilxBvdJrK53fT08KmatwFNpQiIa2ydLpuSpoAfFw-tY90uhL-zI5tcIaAlxJEALw_wcB");
		//to(URL url)
//		URL ur=new URL("https://rudraportfolio-client.onrender.com");
//		driver.navigate().to(ur);
		
		
		driver.get("https://www.instagram.com/reels/DLoJNDzPK3f/");
		Thread.sleep(3000);
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		
		 Navigation nav = driver.navigate();
		
		
		driver.navigate().back();
		Thread.sleep(3000);
		driver.navigate().forward();
		Thread.sleep(3000);
		driver.navigate().refresh();
		
		
		
		Thread.sleep(5000);
		driver.quit();
	}

}
