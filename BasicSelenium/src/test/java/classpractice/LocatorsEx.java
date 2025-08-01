package classpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsEx {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://www.saucedemo.com/v1/");
		d.manage().window().maximize();
		//syntax 3,4
		//d.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
		//d.findElement(By.cssSelector("#password")).sendKeys("secret_sauce");
		//-------------------------------------------------------------
		//syntax4 only for id
		//d.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
		//d.findElement(By.cssSelector("input#password")).sendKeys("secret_sauce");
		//-----------------------------------------------------------------------
		//syntax 5 only for classname 
		//d.findElement(By.cssSelector(".btn_action")).click();
		//=======================================================================
		//syntax6 only for classname
		d.findElement(By.cssSelector("input.btn_action")).click();
		//using css selector syntax 1
		//d.findElement(By.cssSelector("[type='text']")).sendKeys("standard_user");
		//d.findElement(By.cssSelector("[type='password']")).sendKeys("secret_sauce");
		//d.findElement(By.cssSelector("[type='submit']")).click();
		//css selector syntax 2 using html tag
		//d.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("secret_sauce");
		
		//--------------------------------------------------------------------
		//By using id and className locator
		//d.findElement(By.id("user-name")).sendKeys("standard_user");
		//d.findElement(By.id("password")).sendKeys("secret_sauce");
		//d.findElement(By.className("btn_action")).click();

	}

}
