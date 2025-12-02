package webelementsanditsmethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnBooleanSelectMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		
		WebElement excelentsRadioButton = driver.findElement(By.id("pollanswers-1"));
		
		System.out.println("-------Before clicking the radio button--------");
		System.out.println(excelentsRadioButton.isSelected());
		
		excelentsRadioButton.click();
		System.out.println("-------Before clicking the radio button--------");
		System.out.println(excelentsRadioButton.isSelected());
		
		Thread.sleep(3000);
		driver.quit();
	}

}
