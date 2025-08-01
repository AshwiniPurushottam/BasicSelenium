package classpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LocatingFacebook {

	public static void main(String[] args) {
	//WebDriver d = new ChromeDriver();
		WebDriver d = new FirefoxDriver();
	d.get("https://www.facebook.com/");
	d.manage().window().maximize();

	//locating web elements using id and name
	/*d.findElement(By.id("email")).sendKeys("ashumukkanti@gmail.com");
	d.findElement(By.id("pass")).sendKeys("ashuhari");
	d.findElement(By.name("login")).click();*/

	}

}
