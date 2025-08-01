package classpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByMultipleAttribute {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://www.amazon.in");
		d.manage().window().maximize();
		d.findElement(By.xpath("//input[@type='text' and @autocomplete='off']")).sendKeys("jewellery");
		d.findElement(By.xpath("//input[@value='o' or @type='submit']")).click();
		//d.findElement(By.xpath("//a[@href=\"/fresh?ref_=nav_cs_fresh\" and text()='Fresh']")).click();
		//d.findElement(By.xpath("//a[@href=\"/fresh?ref_=nav_cs_fresh\" or text()='F']")).click();
		//d.findElement(By.xpath("//a[contains(@href,'/fres') or text()='F']")).click();
		d.findElement(By.xpath("//a[@href=\"/fresh?ref_=nav_cs_fresh\" or contains(text(),'F')]")).click();
	}
	

}
