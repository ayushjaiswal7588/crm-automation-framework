package organization;

import java.io.IOException;


import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base_utility.BaseClassOfProject;
import generic_utility.FileUtility;
import object_repositery.HomePage;
import object_repositery.OrganizationPage;
@Listeners(listeners_utility.Listen.class)
public class OrganizationTest extends BaseClassOfProject {

	@Test
	public void CreateOrganizationTest() throws InterruptedException, IOException {

		HomePage home = new HomePage(driver);
		home.getOrganizationLink().click();

		OrganizationPage orgPage = new OrganizationPage(driver);
		orgPage.getPulsIconOrg().click();

		String orgName = new FileUtility().getDataFromExcelFile("Organizations", 3, 0);
		orgPage.getAccountName().sendKeys(orgName);

		orgPage.getSaveBtn().click();

		String actOrgName = orgPage.getValue().getText();
		Assert.assertEquals(actOrgName, orgName);
	}
}
