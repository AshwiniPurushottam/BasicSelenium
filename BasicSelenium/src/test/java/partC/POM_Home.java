package partC;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_Home {
	
	//creating constructor
	public POM_Home(WebDriver d)
	{
		this.d=d;
		PageFactory.initElements(d,this);
	
	}
	
	@FindBy(linkText="Register")
	//web elements of homepage
			private WebElement register;
			private WebElement login;
			private WebElement shopping_cart;
			private WebElement wishlist;
			WebDriver d;
	//generating getters of declared web elements
	public WebElement getRegister() {
		return register;
	}
	
	public WebElement getLogin() {
		return login;
	}
	
	public WebElement getShopping_cart() {
		return shopping_cart;
	}
	
	public WebElement getWishlist() {
		return wishlist;
	}
	
	

}
