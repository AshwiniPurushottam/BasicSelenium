package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeyBoardKeys {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://www.saucedemo.com/v1/");
		d.manage().window().maximize();
		//d.findElement(By.id("user-name")).sendKeys("standard_user");
		//----------------------------
		//case1
		/*WebElement pwd = d.findElement(By.id("password"));
		pwd.sendKeys("secret_sauce");
		pwd.sendKeys(Keys.ENTER);*/
		//-------case 2
		//d.findElement(By.id("password")).sendKeys("secret_sauce",Keys.ENTER);
		//case 3-----------------------------------------------------
		//WebElement USERNAME = d.findElement(By.id("user-name"));
		//USERNAME.sendKeys("standard_user");
		//USERNAME.sendKeys(Keys.TAB,"secret_sauce",Keys.ENTER);
		//---------case:4
		//d.findElement(By.id("user-name")).sendKeys("standard_user",Keys.TAB,"secret_sauce",Keys.ENTER);
		//---------------------------------
		//case 5 - usage of control keys
		//WebElement USERNAME = d.findElement(By.id("user-name"));
		//USERNAME.sendKeys("Ashwini",Keys.CONTROL+"a");
		//USERNAME.sendKeys(Keys.CONTROL+"c");
		//USERNAME.sendKeys(Keys.TAB,Keys.CONTROL+"v");
		d.findElement(By.id("user-name")).sendKeys("Ashwini",Keys.CONTROL+"a",Keys.CONTROL+"c",Keys.TAB,Keys.CONTROL+"v");
		
	}

}
