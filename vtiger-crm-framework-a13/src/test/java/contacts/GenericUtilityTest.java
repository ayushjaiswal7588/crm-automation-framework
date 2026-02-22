package contacts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import generic_utility.FileUtility;
import generic_utility.WebDriverUtility;

public class GenericUtilityTest {
	public static void main(String[] args) throws InterruptedException, IOException {
		FileUtility fut=new FileUtility();
		String url=fut.getDataFromPropertiesFile("URL");
		String Username=fut.getDataFromPropertiesFile("username");
		String Password=fut.getDataFromPropertiesFile("password");
		
		String value=fut.getDataFromExcelFile("Contacts", 2, 0);
		
	WebDriver driver = new ChromeDriver(); 
		WebDriverUtility wdu=new WebDriverUtility(driver);
		wdu.maximizeWindow();
		wdu.waitForPageLoad();
//	  driver.manage().window().maximize(); 
//	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); 
	   
	//  Login 
	  driver.get(url); 
	 
	  WebElement username = driver.findElement(By.name("user_name")); 
	  WebElement password = driver.findElement(By.name("user_password")); 
	  username.sendKeys(Username); 
	  password.sendKeys(Password + Keys.ENTER); 
	   
	//  Create contact 
	  driver.findElement(By.linkText("Contacts")).click(); 
	  driver.findElement(By.cssSelector("img[alt='Create Contact...']")).click(); 
	   

	//  Filling Form 
	  String lastName = value; 
	  WebElement lastNameField = driver.findElement(By.name("lastname")); 
	  lastNameField.sendKeys(lastName); 
	   
	   
	//  Save 
	  driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click(); 
	   
	//  Verification 
	  String actLastName = driver.findElement(By.id("dtlview_Last Name")).getText(); 
	   
	  if (actLastName.equals(lastName)) { 
	   System.out.println("Contact Successfully created !!!"); 
	  }else { 
	   System.out.println("Failed....."); 
	  } 
	   
	//  logout 
	  WebElement profile = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']")); 
	   
	  Actions act = new Actions(driver); 
	  act.moveToElement(profile).build().perform(); 
	   
	  driver.findElement(By.linkText("Sign Out")).click(); 
	   
	//  close the browser 
	  Thread.sleep(10000); 
	  driver.quit();
	}
}
