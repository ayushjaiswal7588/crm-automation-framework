package testNG_assertion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {
	@Test
	public void main() {
		System.out.println("Hey");
		
		
		boolean s1= true;
		boolean s2= false;
		
		Assert.assertTrue(s1);
		Assert.assertFalse(s2);
		
		
		String name1="abc";
		String name2="xyz";
		String name3="xyz";
		
		Assert.assertEquals(name2, name3);
		Assert.assertNotEquals(name1, name2);
		
		Object obj1=null;
		Object obj2=new Object();

		
		Assert.assertNull(obj1);
		Assert.assertNotNull(obj2);

		
		
		System.out.println("hii");
	}
}
