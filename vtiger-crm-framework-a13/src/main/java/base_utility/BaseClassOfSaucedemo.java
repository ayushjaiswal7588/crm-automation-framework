package base_utility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseClassOfSaucedemo {
	public WebDriver driver;
	@BeforeClass
	public void openBrowser() {
		String browser= "edge";
		if (browser.equals("chrome")) {
			driver= new ChromeDriver();
		}else if (browser.equals("edge")) {
			System.setProperty("webdriver.edge.driver", "./resources/msedgedriver.exe");
			driver= new EdgeDriver();
		}else if (browser.equals("firefox")) {
			driver= new FirefoxDriver();
		}else {
			driver= new ChromeDriver();
		}
			
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.saucedemo.com/");
	}

	@BeforeMethod
	public void login() throws InterruptedException {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");

		driver.findElement(By.id("login-button")).click();
		Thread.sleep(1000);
	}

	@AfterMethod
	public void logout() {
		driver.findElement(By.id("react-burger-menu-btn")).click();
		driver.findElement(By.id("logout_sidebar_link")).click();
	}

	@AfterClass
	public void closeBrowser() throws InterruptedException {
		Thread.sleep(1500);
		driver.quit();
	}
}
