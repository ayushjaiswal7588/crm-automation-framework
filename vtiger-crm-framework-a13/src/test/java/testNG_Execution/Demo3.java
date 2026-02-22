package testNG_Execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo3 {
	@Test(groups = "reg")
	public void case31() throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		System.out.println("31");
		Thread.sleep(500);
		driver.quit();
	}
	
	@Test(groups = "system")
	public void case32() throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		System.out.println("32");
		Thread.sleep(500);
		driver.quit();
	}
	
	@Test(groups = "reg")
	public void case33() throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		System.out.println("33");
		Thread.sleep(500);
		driver.quit();
	}
}