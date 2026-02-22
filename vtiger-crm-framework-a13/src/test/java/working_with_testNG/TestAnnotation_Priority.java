package working_with_testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestAnnotation_Priority {
	@Test(priority = -1)
	public void case1() {
		Reporter.log("Hey Buddy");
	}
	@Test(priority = 1)
	public void case2() {
		System.out.println("Hey Buddy");
	}
	@Test(priority = 0)
	public void case3() {
		System.out.println("Hey Buddy");
	}
	@Test(priority = -2)
	public void case4() {
		System.out.println("Hey Buddy");
	}
}
