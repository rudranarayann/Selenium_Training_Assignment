package assignments;

import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureTheTitleOfFlipkart {
	public static void main(String[] arg) {
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		String titleOfWebPage=driver.getTitle();
		
		System.out.println(titleOfWebPage);
	}

}
