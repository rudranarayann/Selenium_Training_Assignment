package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnExcelFileReadInDemoWebShopApp {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException  {
		
		//Step 1:Create an Object of FileInputSteram
		FileInputStream file=new FileInputStream("./TestData/demoTestData.xlsx");
		
		//Step 2:Create An object of Respective File
		
		Workbook wb=WorkbookFactory.create(file);
		
		//Step 3:Call the Method
		
		String a = wb.getSheet("Sheet1").getRow(0).getCell(1).toString();//Variable a is url
		String b = wb.getSheet("Sheet1").getRow(3).getCell(1).toString();//Variable b is FirstName
		String c = wb.getSheet("Sheet1").getRow(4).getCell(1).toString();//Variable c is LastNAme
		String d = wb.getSheet("Sheet1").getRow(5).getCell(1).toString();//Variable d is Email
		String e = wb.getSheet("Sheet1").getRow(1).getCell(1).toString();//Variable e is Password
		String f = wb.getSheet("Sheet1").getRow(2).getCell(1).toString();//Variable f is ConfirmPass
		
		
		//Write test Script
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(a);
		
		driver.findElement(By.id("gender-male")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("FirstName")).sendKeys(b);
		Thread.sleep(3000);
		driver.findElement(By.id("LastName")).sendKeys(c);
		Thread.sleep(3000);
		driver.findElement(By.id("Email")).sendKeys(d);
		Thread.sleep(3000);
		driver.findElement(By.id("Password")).sendKeys(e);
		Thread.sleep(3000);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(f);
		Thread.sleep(3000);
		
		driver.findElement(By.id("register-button")).click();
		Thread.sleep(3000);
		
		driver.quit();

	}

}
