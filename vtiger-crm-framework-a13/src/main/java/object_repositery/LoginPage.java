package object_repositery;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	public LoginPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="user_name")
	private WebElement un;
	
	@FindBy(name="user_password")
	private WebElement pwd;
	
	@FindBy(id="submitButton")
	private WebElement loginBtn;
	
	public WebElement getUsername() {
		return un;
	}
	public WebElement getPassword() {
		return pwd;
	}
	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
}
