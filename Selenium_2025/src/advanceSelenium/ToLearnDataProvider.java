package advanceSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ToLearnDataProvider {

	@DataProvider(name="cred")
	public String[][] toSenddata() {
		String [][]s= {
						{"rudra@gmail.com","rudra@123"},
						{"rashmi@gmail.com","rashmi@123"},
						{"suman@gmail.com","sumati@123"}
				
					  };
		
		return s;
	}
	
	@Test(dataProvider = "cred")
	public void toTestCase(String userName,String Password) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.id("email")).sendKeys(userName);
		driver.findElement(By.id("pass")).sendKeys(Password);
		
		driver.quit();
	}
	
	
}
