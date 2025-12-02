package assignments;
import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class AccordingTestCaseHandleLogInFacebookPage {
public static void main(String[] args) {
	String expectedUserName="rudra@gmail.com";
	String expectedPass="rudra@1234";
	String expectedPageTitle="Facebook – log in or sign up";
	
	
	//Open The Browser
	WebDriver driver = new ChromeDriver();
	System.out.println("Browser got Lunched: ");
	driver.manage().window().maximize();
	System.out.println("Browser got maximize");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	//Enter the URL
	driver.get("https://www.facebook.com/");
	System.out.println("Url got Enter: ");
	@Nullable
	String actualTitle = driver.getTitle();
	if(actualTitle.equals(expectedPageTitle)) {
		System.out.println("Navigate Sucessfully: ");
	}else{
		System.out.println("Navigate failed: ");
	}
	
	
	//Enter the userName
	WebElement userNameTextField = driver.findElement(By.id("email"));
	userNameTextField.clear();
	userNameTextField.sendKeys(expectedUserName);
	@Nullable
	String usernameValue = userNameTextField.getAttribute("value");
	
	if(usernameValue.equals(expectedUserName)) {
		System.out.println("User name Sucessfully accept data: ");
	}else {
		System.out.println("User name Not accept data : ");
	}
	
	//Enter the password 
	WebElement actualpass = driver.findElement(By.id("pass"));
	actualpass.clear();
	actualpass.sendKeys(expectedPass);
	@Nullable
	String passwordValue = actualpass.getAttribute("value");
	
	if(passwordValue.equals(expectedPass)) {
		System.out.println("Password text field Sucessfully Accept data: ");
	}else {
		System.out.println("Password text field not accept data: ");
	}
	
	
	//Click on log in button
	WebElement loginBtn = driver.findElement(By.name("login"));
	loginBtn.click();
	System.out.println("The page is Loged in Sucessfully : ");
	
	driver.quit();
	}
}
