package pages;

import org.openqa.selenium.WebDriver;

import objectrepository.Locators;

public class CheckOut {
	WebDriver driver;
	public CheckOut(WebDriver driver) {
		this.driver = driver;
	}
	public void clickCheckout() {
		driver.findElement(Locators.checkout).click();
	}
}
