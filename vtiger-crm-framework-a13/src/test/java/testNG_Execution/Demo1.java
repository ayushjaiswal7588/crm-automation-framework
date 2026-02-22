package testNG_Execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo1 {
	@Test(groups = "reg")
	public void case11() throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		System.out.println("11");
		Thread.sleep(500);
		driver.quit();
	}
	
	@Test(groups = "reg")
	public void case12() throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		System.out.println("12");
		Thread.sleep(500);
		driver.quit();
	}
	
	@Test(groups = "smoke")
	public void case13() throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		System.out.println("13");
		Thread.sleep(500);
		driver.quit();
	}
}
