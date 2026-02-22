package testNG_assertion;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Working_with_SoftAssert {
	@Test
	public void case1() {
		System.out.println("Hey");
		SoftAssert soft=new SoftAssert();
		
		boolean s1= true;
		boolean s2= false;
		
		soft.assertTrue(s2);
		soft.assertFalse(s1);
		
		String name1="abc";
		String name2="xyz";
		String name3="xyz";
		
		soft.assertEquals(name2, name1);
		soft.assertNotEquals(name3, name2);
		
		Object obj1=null;
		Object obj2=new Object();

		soft.assertNull(obj2);
		soft.assertNotNull(obj1);
		
		soft.assertAll();
		
		System.out.println("hii");
	}
}
