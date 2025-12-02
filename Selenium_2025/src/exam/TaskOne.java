package exam;

import org.openqa.selenium.chrome.ChromeDriver;

public class TaskOne {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.get("https://in.kalkifashion.com/");
		Thread.sleep(3000);
		String getTitle = driver.getTitle();
		System.out.println(getTitle);
		Thread.sleep(3000);
		driver.quit();
		

	}

}
