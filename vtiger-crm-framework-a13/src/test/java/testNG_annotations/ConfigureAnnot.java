package testNG_annotations;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import base_utility.BaseClassOfSaucedemo;

public class ConfigureAnnot extends BaseClassOfSaucedemo{
	@Test
	public void addToCart() {
		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
		boolean status = driver.findElement(By.id("remove-sauce-labs-backpack")).isDisplayed();
		if (status) {
			System.out.println("Succesfully added");
		}
	}
	@Test
	public void removeFromCart() {
		driver.findElement(By.id("remove-sauce-labs-backpack")).click();
		boolean status = driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).isDisplayed();
		if (status) {
			System.out.println("Succesfully added");
		}
	}

}
// linked with base utility