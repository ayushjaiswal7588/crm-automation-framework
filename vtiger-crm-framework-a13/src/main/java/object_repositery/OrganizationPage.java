package object_repositery;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {

	public OrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//img[@alt='Create Organization...']")
	private WebElement pulsIcon;

	@FindBy(name = "accountname")
	private WebElement accountName;

	@FindBy(id = "account_no")
	private WebElement AccountNo;

	@FindBy(id = "email1")
	private WebElement email;

	@FindBy(name = "industry")
	private WebElement industryDD;

	@FindBy(xpath = "//input[@value='  Save  ']")
	private WebElement saveBtn;

	@FindBy(id = "dtlview_Organization Name")
	private WebElement verify;

	public WebElement getAccountName() {
		return accountName;
	}

	public WebElement getAccountNo() {
		return AccountNo;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getIndustryDD() {
		return industryDD;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getPulsIconOrg() {
		return pulsIcon;
	}

	public WebElement getValue() {
		return verify;
	}

}