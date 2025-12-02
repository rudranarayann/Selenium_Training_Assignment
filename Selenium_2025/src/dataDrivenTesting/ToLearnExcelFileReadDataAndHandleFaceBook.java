package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnExcelFileReadDataAndHandleFaceBook {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		
		//Step 1: Create an object of FileInpuStream
		
		FileInputStream fis=new FileInputStream("./TestData/testData.xlsx");
		
		//Step 2: Create an object of Respective file
		
		Workbook wb=WorkbookFactory.create(fis);
		
		//Step 3:Call The method
		
		String a = wb.getSheet("Sheet1").getRow(0).getCell(1).toString();//Variable a is url
		String b = wb.getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();//Variable b is UserName
		String c = wb.getSheet("Sheet1").getRow(2).getCell(1).toString();//Variable c is Password
		
		
		//Write Test Script 
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(a);
		Thread.sleep(3000);
		
		driver.findElement(By.id("email")).sendKeys(b);
		Thread.sleep(3000);
		driver.findElement(By.id("pass")).sendKeys(c);
		Thread.sleep(3000);
		
		driver.quit();
		
		

	}

}
