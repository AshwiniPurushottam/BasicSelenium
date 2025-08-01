package classpractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Traversing {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://www.flipkart.com");
		d.manage().window().maximize();
		d.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("iphone");
		d.findElement(By.xpath("//button[@class='_2iLD__']")).click();
		List<WebElement> phone = d.findElements(By.xpath("//div[@class='KzDlHZ']"));
		List<WebElement> cost = d.findElements(By.xpath("//div[@class='Nx9bqj _4b5DiR']"));
		String priceString;
		
		for(int i=0;i<cost.size();i++)
		{
			priceString=cost.get(i).getText().substring(1).replace(",", "");
			
			int[] priceInt = null;
			priceInt[i] = Integer.parseInt(priceString);
			if(priceInt[i]<=70000)
			{
				System.out.println(phone.get(i).getText()+" "+priceInt[i]);
			}
		}
		
	}

}
