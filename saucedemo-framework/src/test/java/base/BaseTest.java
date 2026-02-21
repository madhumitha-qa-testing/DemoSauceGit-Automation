package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	protected WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		
	    String browser = utils.ConfigReader.get("browser");
	    if(browser.equalsIgnoreCase("chrome")) {
	    	WebDriverManager.chromedriver().setup();
	    	driver = new ChromeDriver();
	    }
	    else if(browser.equalsIgnoreCase("edge")) {
	    	WebDriverManager.edgedriver().setup();
	    	driver = new EdgeDriver();
	    }
	    else if(browser.equalsIgnoreCase("firefox")) {
	    	WebDriverManager.firefoxdriver().setup();
	    	driver = new FirefoxDriver();
	    }
	    else {
	        throw new RuntimeException("Invalid browser in config");
	    }
		driver.manage().window().maximize();
		driver.get(utils.ConfigReader.get("baseUrl"));
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
	public WebDriver getDriver() {
	    return driver;
	}
	
	

	

}
