package webDriverMethod;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetTitleMethod {

	public static void main(String[] args) {
		// Lunch Browser
		ChromeDriver driver=new ChromeDriver();
		
		//Open the Browser
		
		driver.get("https://www.flipkart.com/");
		
		//Capture the Title
		
		String titleOfWebPage=driver.getTitle();
		
		//Fetch the titleOfWebPage
		System.out.println(titleOfWebPage);
		
		

	}

}
