package partB;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ActionsClassTest{
	@Test
	public void actionsClass()  {
		WebDriver d = new ChromeDriver();
		//d.get("https://www.saucedemo.com/v1/");
	//	d.manage().window().maximize();
		//case: 1
		//WebElement username = d.findElement(By.name("user-name"));
		//WebElement pwd = d.findElement(By.name("password"));
		//WebElement login = d.findElement(By.id("login-button"));
		//Actions a = new Actions(d);
		//a.sendKeys(username,"standard_user").perform();
		//a.sendKeys(pwd, "secret_sauce").perform();
		//a.click(login).perform();
		//---------case 2----------
		//a.sendKeys(username, "standard_user").sendKeys(pwd, "secret_sauce").click(login).build().perform();
		//d.get("https://www.flipkart.com");
		//d.manage().window().maximize();
		//=============case 3
		//WebElement ele = d.findElement(By.xpath("//span[text()='Fashion']"));
		//Actions a = new Actions(d);
		//a.moveToElement(ele).perform();
		//==========case 4
		//WebElement ele = d.findElement(By.xpath("//span[text()='Mobiles']"));
		//Actions a = new Actions(d);
		//a.contextClick(ele).perform();
		//==========================
		//d.get("https://jqueryui.com/resources/demos/droppable/default.html ");
		//WebElement drag = d.findElement(By.id("draggable"));
		//WebElement drop = d.findElement(By.id("droppable"));
		//Actions a = new Actions(d);
		//a.clickAndHold(drag).perform();
		//a.release(drop).perform();
		//a.clickAndHold(drag).release(drop).perform();
		//double click
		//d.get("https://demo.guru99.com/test/simple_context_menu.html");
		//WebElement doubleclick = d.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		//Actions a = new Actions(d);
		//a.doubleClick(doubleclick).perform();
		//======================================
		d.get("https://www.makemytrip.com");
		d.manage().window().maximize();
		Actions a = new Actions(d);
		a.moveByOffset(100, 200).click().perform();
		
		d.quit();
		
		
		
		
	}

}
