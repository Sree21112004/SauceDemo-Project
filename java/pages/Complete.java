package pages;

import org.openqa.selenium.WebDriver;

import objectrepository.Locators;

public class Complete {
	WebDriver driver;
	public Complete(WebDriver driver) {
		this.driver = driver;
	}
	public void clickHome() {
		driver.findElement(Locators.backHome).click();
	}
}
