package products;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base_utility.BaseClassOfProject;
import generic_utility.FileUtility;
import object_repositery.HomePage;
import object_repositery.ProductPage;
@Listeners(listeners_utility.Listen.class)
public class ProductsTest extends BaseClassOfProject {

	@Test
	public void CreateProductsTest() throws InterruptedException, IOException {

		HomePage hp = new HomePage(driver);
		hp.getProductLink().click();

		ProductPage pp = new ProductPage(driver);
		pp.getpulsIcon().click();

		String productName = new FileUtility().getDataFromExcelFile("Products", 3, 0);
		pp.getproductName().sendKeys(productName);

		pp.getsaveBtn().click();

		String actProductName = pp.getverify().getText();
		Assert.assertEquals(actProductName, productName);
	}
}
