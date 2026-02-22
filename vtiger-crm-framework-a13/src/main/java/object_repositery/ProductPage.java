package object_repositery;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

	public ProductPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement pulsIcon;
	@FindBy(name = "productname")
	private WebElement productName;
	@FindBy(xpath = "//input[@value='  Save  ']")
	private WebElement saveBtn;
	@FindBy(id = "dtlview_Product Name")
	private WebElement verify;
	
	public WebElement getpulsIcon() {
		return pulsIcon;
	}

	public WebElement getproductName() {
		return productName;
	}

	public WebElement getsaveBtn() {
		return saveBtn;
	}

	public WebElement getverify() {
		return verify;
	}

}
