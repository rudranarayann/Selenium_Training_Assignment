package miniProjBasedOnAdvanceSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BasedClass {

	public WebDriver driver;
	public String expectedTitle = "Demo Web Shop. Login";

	@Parameters("browsers")
	@BeforeClass
	public void toLunchedBrowser( @Optional("Chrome")String bname) {

		if (bname.equals("Chrome")) {
			driver = new ChromeDriver();
		} else if (bname.equals("Firefox")) {
			driver = new FirefoxDriver();
		} else if (bname.equals("Edge")) {
			driver = new EdgeDriver();
		}

		Reporter.log("Browser got Lunched ", true);
		driver.manage().window().maximize();
		Reporter.log("Webpage got maximized", true);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@BeforeMethod
	public void toNavigateAppLogin() {
		driver.get("https://demowebshop.tricentis.com/");

		driver.findElement(By.linkText("Log in")).click();

		String actualTitle = driver.getTitle();
		if (expectedTitle.equals(actualTitle)) {
			Reporter.log("Login page got loaded sucessfully", true);
		} else {
			Reporter.log("Login page failed", true);
		}

		driver.findElement(By.id("Email")).sendKeys("sethichinmay2003@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Chiku@123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();

	}

	@AfterMethod
	public void toLogOut() {
		driver.findElement(By.linkText("Log out")).click();
		Reporter.log("Demo webShop got LogOut", true);

	}

	@AfterClass
	public void toCloseBrowser() {
		driver.quit();
		Reporter.log("Close the browser", true);
	}

}
