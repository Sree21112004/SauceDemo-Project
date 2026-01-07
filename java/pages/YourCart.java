package pages;

import org.openqa.selenium.WebDriver;

import objectrepository.Locators;

public class YourCart {
	private WebDriver driver;
	public YourCart(WebDriver driver) {
		this.driver = driver;
	}
	

	public void clickCart() {
		driver.findElement(Locators.yourCart).click();
	}
}
