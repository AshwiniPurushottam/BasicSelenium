package classpractice;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintingPhoneNames {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://www.flipkart.com");
		d.manage().window().maximize();
		d.findElement(By.cssSelector("input.Pke_EE")).sendKeys("iphone");
		d.findElement(By.cssSelector("button._2iLD__")).click();
		 List<WebElement> name = d.findElements(By.className("KzDlHZ"));
		 List<WebElement> cost = d.findElements(By.cssSelector("[class='Nx9bqj _4b5DiR']"));
		
	for(int i =0; i<cost.size();i++)
	{
		System.out.println(name.get(i).getText()+" "+cost.get(i).getText());
	}
			
			
			
			}
		 }
	
