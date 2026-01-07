package pages;
import objectrepository.Locators;
import org.openqa.selenium.WebDriver;

public class SelectProduct {
	
	private WebDriver driver;
	
	public SelectProduct(WebDriver driver) {
		this.driver = driver;
		//driver.findElement(Locators.selectProduct).click();
	}
	public void clickProduct() {
		driver.findElement(Locators.selectProduct).click();
	}
}
