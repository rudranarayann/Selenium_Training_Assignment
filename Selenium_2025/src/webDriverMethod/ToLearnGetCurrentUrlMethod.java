package webDriverMethod;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetCurrentUrlMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		String titleOfWebPage=driver.getTitle();
		System.out.println(titleOfWebPage);
		
		String captureOfWebPage=driver.getCurrentUrl();
		System.out.println(captureOfWebPage);

	}

}
