package products;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class GetDataFromPropertiesTest {
	public static void main(String[] args) throws InterruptedException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/commondata.properties");
		Properties pro=new Properties();
		pro.load(fis);
		String URL=pro.getProperty("URL");
		String Username=pro.getProperty("username");
		String Password=pro.getProperty("password");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// Login
		driver.get(URL);

		WebElement username = driver.findElement(By.name("user_name"));
		WebElement password = driver.findElement(By.name("user_password"));
		username.sendKeys(Username);
		password.sendKeys(Password + Keys.ENTER);

		// Create contact
		driver.findElement(By.linkText("Products")).click();
		driver.findElement(By.cssSelector("img[alt='Create Product...']")).click();

		// Filling Form
		String productName = "LaserJetPrint5000";
		WebElement productNameField = driver.findElement(By.name("productname"));
		productNameField.sendKeys(productName);

		// Save
		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();

		// Verification
		String actProductName = driver.findElement(By.id("dtlview_Product Name")).getText();

		if (actProductName.equals(productName)) {
			System.out.println("Product Successfully created !!!");
		} else {
			System.out.println("Failed.....");
		}

		// logout
		WebElement profile = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));

		Actions act = new Actions(driver);
		act.moveToElement(profile).build().perform();

		driver.findElement(By.linkText("Sign Out")).click();

		// close the browser
		Thread.sleep(10000);
		driver.quit();
	}
}
