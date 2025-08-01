package classpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class StartsWith {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://demowebshop.tricentis.com/");
		d.manage().window().maximize();
		d.findElement(By.xpath("//a[@class='ico-login']")).click();
		//d.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
		//String errmsg = d.findElement(By.xpath("//span[starts-with(text(),'Login ')]")).getText();
		//System.out.println("Displaying error message: "+errmsg);
		 WebElement search = d.findElement(By.xpath("//input[@id='small-searchterms']"));
		 d.findElement(RelativeLocator.with(By.tagName("input")).near(search)).click();
		 
	}

}
