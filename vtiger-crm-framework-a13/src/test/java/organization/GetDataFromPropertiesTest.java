package organization;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class GetDataFromPropertiesTest {
	public static void main(String[] args) throws InterruptedException, IOException {
		
        FileInputStream fis= new FileInputStream("./src/test/resources/commonData.properties");
		
		Properties pro= new Properties();
		pro.load(fis);
		
//		String Browser= pro.getProperty("browser");
		String URL= pro.getProperty("URL");
		String Username= pro.getProperty("un");
		String Password= pro.getProperty("pwd");

		// -------------------------------
		// Step 1: Browser Initialization
		// -------------------------------
		String browser="chrome";
		WebDriver driver;
		
		/**
		 * Launching the appropriate browser based on the given string.
		 * Supports: Chrome, Edge, Firefox
		 */
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get(URL);
		
		// -------------------------------
		// Step 2: Login to Application
		// -------------------------------
		
		WebElement username= driver.findElement(By.name("user_name"));
		WebElement password= driver.findElement(By.name("user_password"));
		WebElement loginBtn= driver.findElement(By.id("submitButton"));
		
		username.sendKeys(Username);
		password.sendKeys(Password);
		loginBtn.submit();
		
		// -------------------------------
		// Step 3: Navigate to Organizations
		// -------------------------------
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.cssSelector("img[src='themes/softed/images/btnL3Add.gif']")).click();
		
		// -------------------------------
		// Step 4: Fill Form
		// -------------------------------

		
		WebElement OrgName=driver.findElement(By.cssSelector("input[name='accountname']"));
		String OrganizationName = "Beta Solutions";	// Test data for Last Name field
		OrgName.sendKeys(OrganizationName);
		
		WebElement Website=driver.findElement(By.cssSelector("input[name='website']"));
		Website.sendKeys("www.beta.io");
		
		WebElement Phone=driver.findElement(By.cssSelector("input[id='phone']"));
		Phone.sendKeys("9123456780");
		
		// -------------------------------
		// Step 5: Save Contact
		// -------------------------------
		driver.findElement(By.cssSelector("input[ class='crmbutton small save']")).click();
		
		// -------------------------------
		// Step 6: Verification
		// -------------------------------
		
		String actOrganizationName = driver.findElement(By.id("dtlview_Organization Name")).getText();

		boolean OrganizationNameStatus = actOrganizationName.equals(OrganizationName);

		if (OrganizationNameStatus) {
			System.out.println("Organization created successfully!!!");
		} else {
			System.out.println("Failed to create contact...");
		}
		
		// -------------------------------
		// Step 7: Logout
		// -------------------------------
		Actions act = new Actions(driver);
		WebElement profile = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		act.moveToElement(profile).build().perform();

		driver.findElement(By.linkText("Sign Out")).click();

		// -------------------------------
		// Step 8: Close Browser
		// -------------------------------
		Thread.sleep(3000);
		driver.quit();
	}
}