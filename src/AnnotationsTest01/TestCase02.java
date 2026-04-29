package AnnotationsTest01;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestCase02 {
	@Test
	public void zee5() {
		Reporter.log("ZEE 5 subscription is renewed",true);
	}
	@Test
	public void prime() {
		Reporter.log("prime subscription is renewed",true);
	}
}
