//Write an Automations Tools Lunched Browser And navigate KFC application

package assignments;

import org.openqa.selenium.chrome.ChromeDriver;

public class LunchKFC {

	public static void main(String[] arg) {
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://online.kfc.co.in/");
	}
}
