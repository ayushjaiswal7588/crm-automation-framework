package working_with_testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestAnnotation_InvocationCount {
	@Test(invocationCount = 5, threadPoolSize = 4, enabled = false)
	public void case1() throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		Thread.sleep(500);
		driver.quit();
	}
	@Test(alwaysRun = true)
	public void case2(){
		System.out.println("Hey Dinga");
	}
	@Test()
	public void case3(){
		System.out.println("Hey Minga");
	}
}
