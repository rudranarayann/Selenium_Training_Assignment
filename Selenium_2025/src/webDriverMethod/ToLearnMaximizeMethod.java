package webDriverMethod;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnMaximizeMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver =new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		Thread.sleep(3000);
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		driver.manage().window().minimize();
		
		Thread.sleep(4000);
		
		driver.manage().window().fullscreen();

	}

}
