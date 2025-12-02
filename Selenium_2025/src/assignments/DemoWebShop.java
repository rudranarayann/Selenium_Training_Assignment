package assignments;

import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
		driver.navigate().to("https://rudraportfolio-client.onrender.com");
		Thread.sleep(4000);
		
		String curUrl = driver.getCurrentUrl();
		
		System.out.println(curUrl);
		
		String capTitle = driver.getTitle();
		
		System.out.println(capTitle);
		
		String sessionId = driver.getWindowHandle();
		
		System.out.println(sessionId);
		
		Thread.sleep(3000);
		
		driver.navigate().refresh();
		
		driver.quit();
		
		
	}

}
