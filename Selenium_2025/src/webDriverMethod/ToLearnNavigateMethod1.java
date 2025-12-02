package webDriverMethod;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnNavigateMethod1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeDriver driver=new ChromeDriver();
		
		Thread.sleep(3000);
		driver.manage().window().minimize();
		
		driver.get("https://www.google.com");
		System.out.println("Open Google: ");
		Thread.sleep(3000);
		
		driver.navigate().to("https://www.bing.com");
		System.out.println("Open Bigbang: ");
		Thread.sleep(3000);
		
		driver.navigate().back();
		System.out.println("Back to Google: ");
		Thread.sleep(3000);
		
		driver.navigate().forward();
		System.out.println("Forword to Bing : ");
		Thread.sleep(3000);
		
		driver.navigate().refresh();
		System.out.println("Refresh Bigbang: ");
		Thread.sleep(3000);
		
		driver.quit();
		
		
		
		
		
		
	}

}
