package webDriverMethod;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnQuitMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.zomato.com/bangalore/delivery");
		
		Thread.sleep(3000);
		
		driver.quit();
		

	}

}
