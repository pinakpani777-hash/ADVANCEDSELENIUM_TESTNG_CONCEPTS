package AnnotationsTest01;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestCase04 extends TestCase03 {
	@Test
	public void subscriptions() {
		
		Reporter.log("Hotstar and Netflix subscriptions is ended",true);
	}
	@Test	
    public void subscriptions1() {
		
		Reporter.log("Zee5 and Prime Subscriptions",true);
	}
	

}
