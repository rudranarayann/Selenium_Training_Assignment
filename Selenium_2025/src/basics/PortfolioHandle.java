package basics;

import org.openqa.selenium.chrome.ChromeDriver;

public class PortfolioHandle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://rudraportfolio-client.onrender.com");
		
		String curUrl = driver.getCurrentUrl();
		System.out.println(curUrl);
		
		String gettitel = driver.getTitle();
		System.out.println(gettitel);
		
		String pagesrc = driver.getPageSource();
		System.out.println(pagesrc);
		
		Thread.sleep(3000);
		
		driver.manage().window().fullscreen();
		Thread.sleep(3000);
		
		driver.quit();
		
	}

}
