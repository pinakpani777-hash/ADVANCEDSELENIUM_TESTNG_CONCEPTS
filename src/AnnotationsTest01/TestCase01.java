package AnnotationsTest01;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestCase01 {
	@Test
	public void hotstarSubscription() {
		
		Reporter.log("The Hotstar subscription is renewed",true);
		
	}
	@Test
	public void netflixSubscription() {
		
		Reporter.log("Netflix Subscription is renewed",true);
	}

}
