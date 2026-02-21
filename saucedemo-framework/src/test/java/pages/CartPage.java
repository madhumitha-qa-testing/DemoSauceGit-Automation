package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	
	protected WebDriver driver;
	
	public CartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(className = "title")
	WebElement CartPageTitle;
	
	@FindBy(className = "inventory_item_name")
	List<WebElement> CartProductName;
	
	@FindBy(id = "checkout")
	WebElement CheckOutButton;
	
	public String VerifyCartTittle() {
		return CartPageTitle.getText();
	}
	
	public List<String> getProductList() {
		return CartProductName.stream().map(WebElement::getText).toList();
	}
	public void clickOnCheckOut() {
		CheckOutButton.click();
	}
	
	public boolean isProductonCart(String name) {
		return getProductList().stream().allMatch(p->p.equalsIgnoreCase( name));
	}
	
	

}
