package classpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteXpath {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://www.saucedemo.com/v1/");
		d.manage().window().maximize();
		//Absolute Path
		//d.findElement(By.xpath("html/body/div[2]/div[1]/div/div/form/input[1]")).sendKeys("standard_user");
		//d.findElement(By.xpath("html/body/div[2]/div[1]/div/div/form/input[2]")).sendKeys("secret_sauce");
		//d.findElement(By.xpath("html/body/div[2]/div[1]/div/div/form/input[3]")).click();
		//relative path using attributename and attribute value
		d.findElement(By.xpath("//input[@data-test='username']")).sendKeys("standard_user");
		d.findElement(By.xpath("//input[@type='password']")).sendKeys("secret_sauce");
		d.findElement(By.xpath("//input[@class='btn_action']")).click();
		
	}

}
