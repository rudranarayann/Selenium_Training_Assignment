package takescreenoshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ToLearnWebElementTakeScreenShot {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.udemy.com/?utm_so" + "urce=adwords-brand&utm_medium=udemyads&u"
				+ "tm_campaign=Brand-Udemy_la.EN_cc.India" + "_dev.&campaigntype=Search&portfolio=B"
				+ "randDirect&language=EN&product=Cours" + "e&test=&audience=Keyword&topic=&priorit"
				+ "y=&utm_content=deal4584&utm_term=_._ag_133043842301_"
				+ "._ad_595460368494_._kw_udemy_._de_c_._dm__._pl__._ti_aud"
				+ "-1738475842996:kwd-296956216253_._li_9198210_._pd__._&matcht"
				+ "ype=b&gad_source=1&gad_campaignid=17099057432&gbraid=0AAAAADR"
				+ "OdO0UhPOhhX_602PqrkMMwww8E&gclid=CjwKCAjwxrLHBhA2EiwAu9EdM33iFp"
				+ "fmT6hBTZWtl_98_3W0d8w8ZALjOtvYdymFe_Vg4-_0RlT-fhoCRf4QAvD_BwE");
		Thread.sleep(3000);

		File temp = driver.findElement(By.xpath("//img[@alt='Udemy' and @loading='lazy']"))
				.getScreenshotAs(OutputType.FILE);

		File src = new File("./errorShot1/Udemy.png");

		FileHandler.copy(temp, src);
	}

}
