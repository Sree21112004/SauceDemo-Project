package utils;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class Base {

	Properties prop;
	public static WebDriver driver;
	@BeforeClass
	public void setUp() {
		launchBrowser();
	}
	@AfterClass
	public void afterClass() {
	}

	public void launchBrowser() {
		prop = PropertyReader.readProperty();
		String browser = prop.getProperty("Browser");
		String url = prop.getProperty("URL");
		Map<String, Object> prefs = new HashMap<>(); 
		prefs.put("credentials_enable_service", false); 
		prefs.put("profile.password_manager_leak_detection",false); 
		
		
		if (browser.equalsIgnoreCase("chrome")) {
			ChromeOptions options = new ChromeOptions(); 
			options.setExperimentalOption("prefs", prefs); 
			driver = new ChromeDriver(options);
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			throw new RuntimeException("Invalid browser name: "+browser);
		}
		driver.manage().window().maximize();
		driver.get(url);
	}
}
