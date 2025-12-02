package pomRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

	@FindBy(linkText = "Register")
	private WebElement registerLink;

	@FindBy(linkText = "Log in")
	private WebElement loginLink;

	@FindBy(xpath = "//span[text()='Shopping cart']")
	private WebElement shoppingCartLink;

	@FindBy(xpath = "//span[text()='Wishlist']")
	private WebElement wishListLink;
	
	public WebElement getRegisterLink() {
		return registerLink;
	}
	
	public WebElement getShoppingCartLink() {
		return shoppingCartLink;
	}
	
	public WebElement getLoginLink() {
		return loginLink;
	}
	
	public WebElement getWishListLink() {
		return wishListLink;
	}

}
