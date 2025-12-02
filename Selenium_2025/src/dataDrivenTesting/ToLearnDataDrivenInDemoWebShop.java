package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnDataDrivenInDemoWebShop {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		//Step 1:Create Object Of fileinput strean
		FileInputStream src=new FileInputStream("./TestData/demoWebShopData.properties");
		
		//Step 2:Create Object of Respectative file
		Properties prop=new Properties();
		
		//Step 3:Call the method
		
		prop.load(src);
		
		String a = prop.getProperty("url");
		String b = prop.getProperty("firstName");
		String c = prop.getProperty("lastName");
		String d = prop.getProperty("email");
		String e = prop.getProperty("pass");
		
		//Test script
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.get(a);
		
		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys(b);
		driver.findElement(By.id("LastName")).sendKeys(c);
		driver.findElement(By.id("Email")).sendKeys(d);
		driver.findElement(By.id("Password")).sendKeys(e);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(e);
		
//		driver.findElement(By.id("register-button")).click();
		
		driver.quit();
		
		

	}

}
