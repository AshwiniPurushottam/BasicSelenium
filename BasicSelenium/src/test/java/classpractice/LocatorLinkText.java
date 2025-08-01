package classpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorLinkText {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://www.flipkart.com");
		d.manage().window().maximize();
		//--------------------------------------------------
		//d.findElement(By.partialLinkText("Bookings")).click();
		//d.findElement(By.linkText("Mobiles")).click();
		//-------------------------------------------------------------
		//locating using css selector
		//d.findElement(By.cssSelector("[type='text']")).sendKeys("bluetooth");
		//d.findElement(By.cssSelector("button[aria-label='Search for Products, Brands and More']")).click();
		//---------------------------------------------------------------------------------------------
		//syntax1,2
		//d.findElement(By.cssSelector("a[aria-label='Grocery']")).click();
		/*d.get("https://www.amazon.in");
		d.manage().window().maximize();
		//linkText locator- visible text available between tags
		//d.findElement(By.linkText("MX Player")).click(); 
		d.findElement(By.id("twotabsearchtextbox")).sendKeys("bluetooth");
		d.findElement(By.id("nav-search-submit-button")).click();
		//partial link text we can keep partial text available between tags
		d.findElement(By.partialLinkText("Deals")).click();*/
	}

}
