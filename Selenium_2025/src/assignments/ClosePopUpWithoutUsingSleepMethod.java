package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ClosePopUpWithoutUsingSleepMethod {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.woodenstreet.com/?" + "tw_source=google&tw_adid=776566670827&tw_"
				+ "campaign=14220867988&tw_kwdid=kwd-343527387996&ad_"
				+ "source=google&ad_id=776566670827&campaign_id=14220867988&adgroup_"
				+ "id=125331114403&keyword=wooden%20street&placement=s%3e&gad_source="
				+ "1&gad_campaignid=14220867988&gbraid=0AAAAAC-R-9tD6PN4LuJ"
				+ "-lxuDYmoYRm8YO&gclid=CjwKCAjwxrLHBhA2EiwAu9EdMyubmSwiVYD6zT-"
				+ "W4I1p_iqZatro2W4FV5dErhl_cNoj5aYVXAIw1RoCPNUQAvD_BwE");

		try {
			WebElement closeBtn = driver.findElement(By.xpath("//span[text()='Close']/.."));
			Thread.sleep(3000);
			closeBtn.click();
			System.out.println("Pop-Up closed sucessfully ");
		} catch (Exception e) {
			System.out.println(e);
		}

	}
}
