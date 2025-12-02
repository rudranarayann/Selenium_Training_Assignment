package assignments;

import org.openqa.selenium.chrome.ChromeDriver;

public class HandlePolarPage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		
		Thread.sleep(2000);
		
		driver.manage().window().maximize();
		
		driver.get("https://polarbear.co.in/");
		
		String titleOfWebpage=driver.getTitle();
		System.out.println(titleOfWebpage);
		
		String captureUrl=driver.getCurrentUrl();
		System.out.println(captureUrl);
		
		driver.quit();
		

	}

}
