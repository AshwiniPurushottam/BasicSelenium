package partB;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleWebElements {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://www.flipkart.com");
		d.manage().window().maximize();
		List<WebElement> allLinks = d.findElements(By.xpath("//a"));
		int count=0;
		for(WebElement link : allLinks)
		{
			System.out.println(link.getAttribute("href"));
			count++;
		}
		
		System.out.println("No. of links --->"+count);
	}

}
