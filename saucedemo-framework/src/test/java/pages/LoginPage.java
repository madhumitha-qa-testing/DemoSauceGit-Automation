package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "user-name")
	private WebElement UserName;
	
	@FindBy(id = "password")
	private WebElement Password;
	
	@FindBy(id = "login-button")
	private WebElement submit;
	
	@FindBy(css = ".error-message-container.error")
	private WebElement errorMessage;
	
	public void enterUserName(String user) {
		 UserName.sendKeys(user);
	}
	
	public void enterPassword(String pass) {
		Password.sendKeys(pass);
	}
	
	public void submitButton() {
		submit.click();;
	}
	
	public String getErrorText() {
		return errorMessage.getText();
	}
	
	public void Login(String user, String pass) {
		enterUserName(user);
		enterPassword(pass);
		submitButton();
	}
}
