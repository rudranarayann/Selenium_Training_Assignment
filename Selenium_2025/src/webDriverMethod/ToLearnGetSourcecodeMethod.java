package webDriverMethod;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetSourcecodeMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.zomato.com/bangalore/delivery");
		
		String getpageSouceCode=driver.getPageSource();
		
		System.out.println(getpageSouceCode);

	}

}
