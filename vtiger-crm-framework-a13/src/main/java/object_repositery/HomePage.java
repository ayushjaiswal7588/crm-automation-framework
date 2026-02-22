package object_repositery;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Organizations")
	private WebElement orglink;
	@FindBy(linkText = "Contacts")
	private WebElement contactlink;
	@FindBy(linkText = "Products")
	private WebElement productlink;

	public WebElement getOrganizationLink() {
		return orglink;
	}

	public WebElement getContactLink() {
		return contactlink;
	}

	public WebElement getProductLink() {
		return productlink;
	}

	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement profileIcon;

	@FindBy(linkText = "Sign Out")
	private WebElement signOutBtn;

	public WebElement getProfile() {
		return profileIcon;
	}

	public WebElement getSignOutBtn() {
		return signOutBtn;
	}
}
