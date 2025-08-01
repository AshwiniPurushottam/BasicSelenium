package classpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://demowebshop.tricentis.com/register ");
		d.manage().window().maximize();
		d.findElement(By.linkText("Register")).click();
		d.findElement(By.cssSelector("[id='gender-female']")).click();
		d.findElement(By.id("FirstName")).sendKeys("M");
		d.findElement(By.id("LastName")).sendKeys("Ashwini");
		d.findElement(By.id("Email")).sendKeys("ashumukkanti@gmail.com");
		d.findElement(By.name("Password")).sendKeys("ashuhari");
		d.findElement(By.name("ConfirmPassword")).sendKeys("ashuhari");
		d.findElement(By.id("register-button")).click();
		
	}

}
