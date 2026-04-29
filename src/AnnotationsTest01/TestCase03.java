package AnnotationsTest01;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class TestCase03 {
	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("This is Before Suite",true);
	}
	@AfterSuite
	public void afterSuite() {
		Reporter.log("This is After Suite",true);
	}
	@BeforeTest
	public void beforeTest() {
		Reporter.log("This is Before Test",true);
	}
	@AfterTest
	public void afterTest() {
		Reporter.log("This is After Test",true);
	}
	@BeforeClass
	public void beforeClass() {
		Reporter.log("This is Before Class Test",true);
	}
	@AfterClass
	public void afterClass() {
		Reporter.log("This is After Class Test",true);
	}
	@BeforeMethod
	public void beforeMethod() {
		Reporter.log("This is Before Method Test",true);
	}
	@AfterMethod
	public void afterMethod() {
		Reporter.log("This is After Method Test",true);
	}
}
