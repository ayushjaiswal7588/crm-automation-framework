package testNG_Execution;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class DataDriven {
	@Parameters({ "bro", "un", "pwd" })
	@Test
	public void CommonData(String bro, String un, String pwd) {
		System.out.println(bro);
		System.out.println(un);
		System.out.println(pwd);
	}
}
