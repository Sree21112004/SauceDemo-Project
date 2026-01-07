package pages;

import org.openqa.selenium.WebDriver;

import objectrepository.Locators;

public class YourInfo {
	WebDriver driver;
	public YourInfo(WebDriver driver) {
		this.driver = driver;
	}
	public void typeYourinfo() {
		driver.findElement(Locators.firstname).sendKeys("Sree");
		driver.findElement(Locators.lastname).sendKeys("Ram");
		driver.findElement(Locators.zipcode).sendKeys("628008");
		driver.findElement(Locators.infocontinue).click();
	}
}
