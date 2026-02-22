package working_with_testNG;

import org.testng.annotations.Test;

public class TestAnnotation_DependOnMethods {
	@Test()
	public void firstname() {
		System.out.println("Dinga");
	}
	@Test(dependsOnMethods = "firstname")
	public void middlename() {
		System.out.println("Chinga");
	}
	@Test(dependsOnMethods = "middlename")
	public void lastname() {
		System.out.println("Minga");
	}
}
