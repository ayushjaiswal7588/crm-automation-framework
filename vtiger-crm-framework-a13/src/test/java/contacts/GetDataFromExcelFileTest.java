package contacts;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class GetDataFromExcelFileTest {
	public static void main(String[] args) throws InterruptedException, IOException {
		FileInputStream file1=new FileInputStream("./src/test/resources/commondata.properties");
		Properties pro=new Properties();
		pro.load(file1);
		String browser=pro.getProperty("browser");
		String URL=pro.getProperty("URL");
		String Username=pro.getProperty("username");
		String Password=pro.getProperty("password");
		
		FileInputStream file2=new FileInputStream("./src/test/resources/Data Driven.xlsx");
		Workbook wb=WorkbookFactory.create(file2);
		Sheet sh=wb.getSheet("Contacts");
		Row row=sh.getRow(4);
		Cell cell=row.getCell(0);
		String value=cell.getStringCellValue();
		
		WebDriver driver;
		
		if(browser.equals("chrome")) {
			driver=new ChromeDriver();
		}else if(browser.equals("edge")) {
			driver=new EdgeDriver();
		}else if(browser.equals("firefox")) {
			driver=new FirefoxDriver();
		}else {
			driver=new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// Login
		driver.get(URL);

		WebElement username = driver.findElement(By.name("user_name"));
		WebElement password = driver.findElement(By.name("user_password"));
		username.sendKeys(Username);
		password.sendKeys(Password + Keys.ENTER);

		// Create contact
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.cssSelector("img[alt='Create Contact...']")).click();

		// Filling Form
		String lastName = value;
		WebElement lastNameField = driver.findElement(By.name("lastname"));
		lastNameField.sendKeys(lastName);

		// Save
		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();

		// Verification
		String actLastName = driver.findElement(By.id("dtlview_Last Name")).getText();

		if (actLastName.equals(lastName)) {
			System.out.println("Contact Successfully created !!!");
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
