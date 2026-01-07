package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import objectrepository.Locators;

public class LoginPage {
	
	private WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	public String validateLogin() {
			driver.findElement(Locators.userName).sendKeys("standard_user");
			driver.findElement(Locators.pass).sendKeys("secret_sauce");
			driver.findElement(Locators.loginButton).click();
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
			}catch(TimeoutException te){
				
			}
			String actResult = driver.findElement(By.className("title")).getText();
			return actResult;
	}
}
