package webDriverMethod;

import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnManageMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.zomato.com/bangalore/delivery");
		
		Thread.sleep(3000);
		//Maximize this webpage
		driver.manage().window().maximize();
		
		Thread.sleep(4000);
		//Minimize this webpage
		driver.manage().window().minimize();
		driver.manage().window().fullscreen();
		
	
		
		

	}

}
