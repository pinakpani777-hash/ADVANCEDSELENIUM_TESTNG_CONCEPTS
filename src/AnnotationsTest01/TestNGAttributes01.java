package AnnotationsTest01;

import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.internal.thread.ThreadTimeoutException;

public class TestNGAttributes01 {
	@Test(timeOut=2000,expectedExceptions=ThreadTimeoutException.class)
	public void login() throws InterruptedException {	
		Thread.sleep(3000);
		Reporter.log("I am inside login Page",true);
	}
	@Test(priority=Integer.MIN_VALUE)
	public void signup() {
		Reporter.log("I am inside signup page",true);
	}
	@Test()
	public void homepage() {
		Reporter.log("I am inside home page ",true);
	}
	@Test()
	public void buyNow() {
		Reporter.log("I am in buyNow Page",true);
	}
	@Test()
	public void logout() {
		Reporter.log("I am inside logout page",true);
	}

}
