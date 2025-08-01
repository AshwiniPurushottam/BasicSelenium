package partC;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class BussinessLogicofPom {
	WebDriver d;
	BussinessLogicofPom(WebDriver d)
	{
		this.d = d;
		PageFactory.initElements(d, this);
	}
	@FindBys({@FindBy(xpath="//input[@name='q']"),@FindBy(xpath="//input[@placeholder='Search for Products, Brands and More']")})
	//@FindBy(xpath = "//input[@name='q']")
	private WebElement search;
	@FindAll({@FindBy(xpath="//button[@class='_2iLD__']"),@FindBy(xpath="//button[@type='submit']")})
	private WebElement searchIcon;
	//instead of using getters methods to access private web elements we can write business logiv
	//Business logic
	/**
	 * @author Ashwini
	 */
	public void searchElement(String e)
	{
		search.sendKeys(e);
		searchIcon.click();
	}
	
}
