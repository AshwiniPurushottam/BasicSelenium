package partC;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.support.PageFactory;

public class POM_register {
	POM_register(WebDriver d)
	{
		this.d=d;
		PageFactory.initElements(d, this);
	}
	@FindBy(xpath="//input[@id='small-searchterms']")
	
	private WebElement search;
	@FindBy(xpath="//input[@type='submit']")
	private WebElement searchClick;
	WebDriver d;
	/**
	 * @author Ashwini
	 */
	public void serachEle()
	{
		search.sendKeys("Puma");
		searchClick.click();
	}
//	public WebElement getSearchClick() {
//		return searchClick;
//	}
//public WebElement getSearch() {
//		return search;
//	}

	
	
	

}
