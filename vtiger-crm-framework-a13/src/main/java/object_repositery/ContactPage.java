package object_repositery;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {
	public ContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//img[@alt='Create Contact...']")
	private WebElement pulsIcon;

	@FindBy(name = "lastname")
	private WebElement lastName;

	@FindBy(xpath = "//input[@value='  Save  ']")
	private WebElement saveBtn;

	@FindBy(id="dtlview_Last Name")
	private WebElement verify;
	
	public WebElement getLastName() {
		return lastName;
	}
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	public WebElement getPulsIconCont() {
		return pulsIcon;
	}
	
	public WebElement getData() {
		return verify;
	}
}
