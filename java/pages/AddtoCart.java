package pages;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import objectrepository.Locators;

public class AddtoCart {
	private WebDriver driver;
	
	public AddtoCart(WebDriver driver) {
		this.driver = driver;
	}
	public void addtoCart() {
		driver.findElement(Locators.addToCart).click();
	}
	public void countVerify() {
		String count = driver.findElement(Locators.loginVerify).getText();
		Assert.assertEquals(count, 1);
	}
}
