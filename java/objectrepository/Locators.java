package objectrepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Locators {
	public static WebDriver driver;
	public static By userName = By.id("user-name");
	public static By pass = By.name("password");
	public static By loginButton = By.id("login-button");
	public static By loginVerify = By.cssSelector("[data-test='title']");
	public static By selectProduct = By.id("item_4_title_link");
	public static By addToCart = By.id("add-to-cart");
	public static By cartCount = By.className("shopping_cart_badge");
	public static By yourCart = By.className("shopping_cart_link");
	public static By checkout = By.id("checkout");
	public static By firstname = By.id("first-name");
	public static By lastname = By.cssSelector("[name='lastName']");
	public static By zipcode = By.id("postal-code");
	public static By infocontinue = By.cssSelector("[name='continue']");
	public static By finish = By.id("finish");
	public static By backHome = By.id("back-to-products");
//	public static WebElement userName = driver.findElement(By.id("user-name"));
//	public static WebElement pass = driver.findElement(By.name("password"));
//	public static WebElement loginButton = driver.findElement(By.id("login-button")) ;
	}
