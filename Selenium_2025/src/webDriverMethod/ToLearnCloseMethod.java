package webDriverMethod;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnCloseMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.zomato.com/bangalore/delivery");

		Thread.sleep(4000);
		
		driver.close();
		
		
	}

}
