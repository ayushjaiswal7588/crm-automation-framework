package generic_utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	WebDriver driver;
	Actions action;
	WebDriverWait wait;
	
	public WebDriverUtility(WebDriver driver) {
		this.driver=driver;
		this.action=new Actions(driver);
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(15));
	}
	public void maximizeWindow() {
		driver.manage().window().maximize();
	}
	public void waitForPageLoad() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	public void hover(WebElement profile) {
		action.moveToElement(profile).build().perform();
	}
}
