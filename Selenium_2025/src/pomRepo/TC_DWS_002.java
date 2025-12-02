package pomRepo;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_DWS_002 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		HomePage hp=new HomePage(driver);
		hp.getLoginLink().click();
		
		LoginPage lp=new LoginPage(driver);
		
		lp.getEmailTextField().sendKeys("sethichinmay2003@gmail.com");
		lp.getPasswordTextField().sendKeys("Chiku@123");
		lp.getRememberMeCheckBox().click();
		lp.getLoginBtn().click();
		driver.quit();

	}

}
