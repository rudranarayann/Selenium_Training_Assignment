package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToReadDataFromPropertyFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		//Step 1: Create an object of FileinputStream and pass the path
		FileInputStream src=new FileInputStream("./testData/testData.properties");
		//Step 2:Create an Object Of property file
		Properties prop=new Properties();
		//Step 3: Call the methods
		prop.load(src);
		
		//Store in the file read value inside a variable
		String a = prop.getProperty("url");
		String b = prop.getProperty("username");
		String c = prop.getProperty("password");
		
		//Test Script
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(a);
		
		driver.findElement(By.id("email")).sendKeys(b);
		driver.findElement(By.id("pass")).sendKeys(c);
		
		driver.quit();
		
		
		

	}

}
