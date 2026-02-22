package working_with_testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestAnnotation_Practice {
	@Test(dataProvider = "getData")
	public void saucelogin(String un, String pass) throws InterruptedException {
		ChromeOptions setting = new ChromeOptions();
		setting.addArguments("--disable-notifications");

		WebDriver driver = new ChromeDriver(setting);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Actions action = new Actions(driver);
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys(un);
		action.sendKeys(Keys.TAB + pass).build().perform();
		driver.findElement(By.id("login-button")).submit();

		driver.findElement(By.xpath("//span[text()='Products']")).isDisplayed();

		Thread.sleep(500);
		driver.quit();
	}

	@DataProvider()
	public String[][] getData() {
		String[][] data = new String[6][2];

		data[0][0] = "standard_user";
		data[0][1] = "secret_sauce";
		data[1][0] = "locked_out_user";
		data[1][1] = "secret_sauce";
		data[2][0] = "problem_user";
		data[2][1] = "secret_sauce";
		data[3][0] = "performance_glitch_user";
		data[3][1] = "secret_sauce";
		data[4][0] = "error_user";
		data[4][1] = "secret_sauce";
		data[5][0] = "visual_user";
		data[5][1] = "secret_sauce";
		return data;
	}
}
