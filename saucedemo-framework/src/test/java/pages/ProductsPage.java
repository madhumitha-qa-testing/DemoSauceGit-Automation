package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage {
	
	protected WebDriver driver;
	
	public ProductsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(className = "title")
	private WebElement PageTittle;
	
	@FindBy(css = ".inventory_item_name ")
	private List<WebElement> AllProducts;
	
	@FindBy(css = ".btn.btn_primary.btn_small.btn_inventory ")
	private List<WebElement> addtocart;
	
	@FindBy(className = "shopping_cart_link")
	private WebElement CartIcon;
	
	public String getPageTitle() {
		return PageTittle.getText();
	}
	
	
	
	@FindBy(className = "shopping_cart_badge")
	WebElement CartCount;
	
	public List<String> getAllProductList() {
		return AllProducts.stream().map(WebElement::getText).toList();
	}
	public void addProductByName(String productName) {
		for(int i = 0; i < AllProducts.size(); i++) {
			String products = AllProducts.get(i).getText();
			
			if(products.equalsIgnoreCase(productName)) {
				addtocart.get(i).click();
		            return;
			}
		}
	}
	public String getCartCount() {
        return CartCount.getText();
    }
	
	
	public void ClickCart() {
		CartIcon.click();
	}
	
	
	

}
