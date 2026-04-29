package testNG_Scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BasicScript {
	
	WebDriver driver;

	@BeforeTest
	public void launchBrowser() {
		
		 driver=new ChromeDriver();
		Reporter.log("Empty browser is launched",true);
	}	
		@Test(priority=0)
		public void enterURL() {
			driver.get("https://www.netflix.com");
			Reporter.log("URL is entered and opened",true);

		}
		
		@Test
		public void getTitle() {
	String title=	driver.getTitle();
	Reporter.log("The title of the page is :"+title,true);
		}
		@Test
		public void getUrl() {
	String url=driver.getCurrentUrl();
	Reporter.log("The url of the page is :"+url,true);
		}
		@AfterTest
		public void killBrowser() {
	driver.quit();
	Reporter.log("The browser is quit",true);
	}
}
