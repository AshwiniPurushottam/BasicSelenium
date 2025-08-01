package classpractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartRelativeXpath {

	public static void main(String[] args) {
	WebDriver d = new ChromeDriver();
	d.get("https://www.flipkart.com");
	d.manage().window().maximize();
	//==========================================================
	//relative xpath attribute nam and attribute value
	d.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("iphone");
	d.findElement(By.xpath("//button[@class='_2iLD__']")).click();
	//========================================================
	/*d.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']")).sendKeys("iphone");
	d.findElement(By.xpath("//button[@title='Search for Products, Brands and More']")).click();
	List<WebElement> iphone = d.findElements(By.xpath("//div[@class='KzDlHZ']"));
	List<WebElement> cost = d.findElements(By.xpath("//div[@class='Nx9bqj _4b5DiR']"));*/
	//===========================================================================================
	//WebElement phone= d.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 256 GB)']/../..//div[@class='Nx9bqj _4b5DiR']"));
	//System.out.println(phone.getText());
	

}
}
