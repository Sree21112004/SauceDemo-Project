package pages;

import org.openqa.selenium.WebDriver;

import objectrepository.Locators;

public class Overview {
	WebDriver driver;
	public Overview(WebDriver driver) {
		this.driver=driver;
	}
	public void clickFinish() {
		driver.findElement(Locators.finish).click();
	}
}
