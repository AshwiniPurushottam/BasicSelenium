package classpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods123 {

	public static void main(String[] args) throws Throwable {
	  
		WebDriver d =new ChromeDriver();
		d.get("https://www.flipkart.com");
		d.manage().window().maximize();
		//method1,2 sendkeys(), click()
		WebElement search = d.findElement(By.xpath("//input[@name='q']"));
		//System.out.println(search.getDomProperty("placeholder"));
		//System.out.println(search.getCssValue("font-size"));
		//System.out.println(search.getAccessibleName());
		System.out.println(search.getText());
		System.out.println(search.getAriaRole());
		//search.sendKeys("puma");
		//method 3- submit()
		//search.submit();
		//method 4 clear()
		Thread.sleep(1000);
		//search.clear();
		Thread.sleep(3000);
		//---------------------------------------------
		//d.get("https://www.facebook.com");
		//d.get("https://www.flipkart.com");
		//d.manage().window().maximize();
		/*WebElement logo = d.findElement(By.xpath("//img[@class='fb_logo _8ilh img']"));
		if(logo.isDisplayed())
		{
			System.out.println("Logo is displayed");
		}
		else
		{
			System.out.println("logo is not displayed");
		}
		WebElement account = d.findElement(By.xpath("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']"));
		if(account.isEnabled())	
		{
			account.click();
		}
		else
		{
			System.out.println("create accoun is not enabled");
		}
		WebElement radio = d.findElement(By.xpath("//input[@value='1']"));
		radio.click();
		if(radio.isSelected())
		{
			System.out.println("radio button is selected");
		}
		else
		{
			System.out.println("radio button is not selected");
		}*/
		//--------------------------------------------------------
		/*WebElement lang = d.findElement(By.xpath("//a[@title='Telugu']"));
		
		System.out.println("x coordinate "+lang.getLocation().getX());
		System.out.println("Y COORDINATE: "+lang.getLocation().getY());
		System.out.println("Height: "+lang.getSize().getHeight());
		System.out.println("Height: "+lang.getSize().getWidth());
		System.out.println("x coordinate "+lang.getRect().getX());
		System.out.println("Y COORDINATE: "+lang.getRect().getY());
		System.out.println("Height: "+lang.getRect().getHeight());
		System.out.println("Height: "+lang.getRect().getWidth());*/
		//--------------------------------------------------------
		// String tag = d.findElement(By.cssSelector("[class='fb_logo _8ilh img']")).getTagName();
		//System.out.println("Tag is "+"<"+tag+">");
		//====================================================
		//WebElement ele = d.findElement(By.xpath("//span[text()='Grocery']"));
		/*System.out.println(ele.getDomProperty("autofocus"));
		WebElement mob = d.findElement(By.xpath("//span[text()='Mobiles']"));
		System.out.println(mob.getDomAttribute("autofocus"));*/
		//System.out.println(ele.getCssValue("font-size"));
		//System.out.println(ele.getCssValue("color"));
		
	}
	

}
