package contacts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base_utility.BaseClassOfProject;
import generic_utility.FileUtility;

import object_repositery.ContactPage;
import object_repositery.HomePage;

@Listeners(listeners_utility.Listen.class)
public class ContactsTest extends BaseClassOfProject{
	
	@Test
	public void CreateContactTest() throws InterruptedException, IOException {

		HomePage hp = new HomePage(driver);
		hp.getContactLink().click();

		ContactPage cp = new ContactPage(driver);
		cp.getPulsIconCont().click();

		String lastName = new FileUtility().getDataFromExcelFile("Contacts", 1, 0);
		cp.getLastName().sendKeys(lastName);

		cp.getSaveBtn().click();

		String actLastName = cp.getData().getText();

		Assert.assertEquals(actLastName, lastName);
	}
}
