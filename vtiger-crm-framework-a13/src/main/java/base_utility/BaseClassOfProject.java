package base_utility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import generic_utility.FileUtility;
import generic_utility.WebDriverUtility;
import object_repositery.HomePage;
import object_repositery.LoginPage;

public class BaseClassOfProject {
	public WebDriver driver;
	public static WebDriver sdriver;
	
	@BeforeClass
	public void OpenBrowser() throws IOException {
		String Browser=new FileUtility().getDataFromPropertiesFile("browser");
		String URL = new FileUtility().getDataFromPropertiesFile("URL");
		
		if (Browser.equals("chrome")) {
			driver = new ChromeDriver();
		}else if (Browser.equals("edge")) {
			driver = new EdgeDriver();
		}else if (Browser.equals("firefox")) {
			driver = new FirefoxDriver();
		}else {
			driver=new ChromeDriver();
		}
		sdriver=driver;
		WebDriverUtility wdu = new WebDriverUtility(driver);
		wdu.maximizeWindow();
		wdu.waitForPageLoad();

		driver.get(URL);
	}
	@BeforeMethod
	public void Login() throws IOException {
		String username = new FileUtility().getDataFromPropertiesFile("username");
		String password = new FileUtility().getDataFromPropertiesFile("password");
		LoginPage lp = new LoginPage(driver);
		lp.getUsername().sendKeys(username);
		lp.getPassword().sendKeys(password);
		lp.getLoginBtn().click();
	}
	@AfterMethod
	public void Logout() {
		WebDriverUtility wdu = new WebDriverUtility(driver);
		HomePage hp = new HomePage(driver);
		WebElement profile = hp.getProfile();
		wdu.hover(profile);
		hp.getSignOutBtn().click();

	}
	@AfterClass
	public void ClossBrowser() throws InterruptedException {
		Thread.sleep(1000);
		driver.quit();
	}
}
