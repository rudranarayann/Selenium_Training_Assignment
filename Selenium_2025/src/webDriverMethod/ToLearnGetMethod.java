package webDriverMethod;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetMethod {

	public static void main(String[] args) {
		
		
		//First To lunch Browser
		
		ChromeDriver driver=new ChromeDriver();
		
		//Open any application using url ex:get(String url)
		
		driver.get("https://www.flipkart.com/");
		driver.get("https://www.facebook.com/");

	}

}
