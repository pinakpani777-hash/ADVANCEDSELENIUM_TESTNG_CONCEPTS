package ParallelExecution;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class TestCase {
	WebDriver driver;
	
	
	@Parameters("browserName")
	@Test
	public void loginTc(String browserName) {
		if(browserName.equals("chrome")) {
			driver=new ChromeDriver();
			System.out.println("The "+browserName+" is launched");
		}
		else if(browserName.equals("firefox")) {
			driver=new FirefoxDriver();
			System.out.println("The "+browserName+" is launched");
		}
	
	
driver.get("https://practicetestautomation.com/practice-test-login/");
driver.findElement(By.id("username")).sendKeys("Student");
driver.findElement(By.id("password")).sendKeys("Password123");
driver.findElement(By.id("submit")).click();
driver.quit();

}
}