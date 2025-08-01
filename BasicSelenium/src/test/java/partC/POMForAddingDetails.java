package partC;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POMForAddingDetails {
	WebDriver d;
	POMForAddingDetails(WebDriver d)
	{
		this.d = d;
		PageFactory.initElements(d, this);
	}
	 @FindBy(xpath="//input[@id='gender-female']")
	 private WebElement gender;
	 @FindBy(xpath="//input[@id='FirstName']")
	 private WebElement firstName;
	 @FindBy(xpath="//input[@id='LastName']")
	 private WebElement lastName;
	 @FindBy(xpath="//input[@id='Email']")
	 private WebElement email;
	 @FindBy(xpath="//input[@id='Password']")
	 private WebElement pwd;
	 @FindBy(xpath="//input[@id='ConfirmPassword']")
	 private WebElement confpwd;
	 @FindBy(xpath="//input[@id='register-button']")
	 private WebElement registerbttn;
	 //instead of using getters, we can write business logic as below
	 /**
	  * @author Ashwini
	  */
	 public void register()
	 {
		 gender.click();
		 firstName.sendKeys("Navi");
		 lastName.sendKeys("Bhavi");
		 email.sendKeys("Bhavi@gmail.com");
		 pwd.sendKeys("Bhavi@2610");
		 confpwd.sendKeys("Bhavi@2610");
		 registerbttn.click();
	 }
	
//	public WebElement getGender() {
//		return gender;
//	}
//	public WebElement getFirstName() {
//		return firstName;
//	}
//	public WebElement getLastName() {
//		return lastName;
//	}
//	public WebElement getEmail() {
//		return email;
//	}
//	public WebElement getPwd() {
//		return pwd;
//	}
//	public WebElement getConfpwd() {
//		return confpwd;
//	}
//	public WebElement getRegisterbttn() {
//		return registerbttn;
//	}

}
