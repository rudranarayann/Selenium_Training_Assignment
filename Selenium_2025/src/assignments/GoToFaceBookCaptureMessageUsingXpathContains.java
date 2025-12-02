package assignments;

import org.openqa.selenium.chrome.ChromeDriver;

public class GoToFaceBookCaptureMessageUsingXpathContains {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		

	}

}
