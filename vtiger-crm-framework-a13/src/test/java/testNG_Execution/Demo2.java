package testNG_Execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo2 {
	@Test(groups = "smoke")
	public void case21() throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		System.out.println("21");
		Thread.sleep(500);
		driver.quit();
	}
	
	@Test(groups = "reg")
	public void case22() throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		System.out.println("22");
		Thread.sleep(500);
		driver.quit();
	}
	
	@Test(groups = "reg")
	public void case23() throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		System.out.println("23");
		Thread.sleep(500);
		driver.quit();
	}
}