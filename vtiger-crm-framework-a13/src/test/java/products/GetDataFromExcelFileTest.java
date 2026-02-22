package products;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class GetDataFromExcelFileTest {
	public static void main(String[] args) throws InterruptedException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/commondata.properties");
		Properties pro=new Properties();
		pro.load(fis);
		String URL=pro.getProperty("URL");
		String Username=pro.getProperty("username");
		String Password=pro.getProperty("password");
		
		FileInputStream fis1=new FileInputStream("./src/test/resources/Data Driven.xlsx");
		Workbook wb=WorkbookFactory.create(fis1);
		Sheet sheet=wb.getSheet("Products");
		String value=sheet.getRow(3).getCell(0).getStringCellValue();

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
		String productName = value;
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
