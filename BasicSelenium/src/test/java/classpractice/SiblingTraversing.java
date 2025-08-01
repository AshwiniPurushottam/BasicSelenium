package classpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SiblingTraversing {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://www.flipkart.com");
		d.manage().window().maximize();
		d.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("iphone");
		d.findElement(By.xpath("//button[@class='_2iLD__']")).click();
		WebElement phoneprice = d.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 256 GB)']/../following-sibling::div[@class='col col-5-12 BfVC2z']//div[@class='Nx9bqj _4b5DiR']"));
		System.out.println(phoneprice.getText());
	}
	

}
