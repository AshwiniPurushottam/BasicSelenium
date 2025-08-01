package partB;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAutoSuggestions {

	public static void main(String[] args) throws Exception {
		WebDriver d = new ChromeDriver();
		d.get("https://www.flipkart.com");
		d.manage().window().maximize();
		d.findElement(By.name("q")).sendKeys("puma");
		Thread.sleep(2000);
		List<WebElement> allsugg = d.findElements(By.xpath("//ul[@class='_1sFryS _2x2Mmc _3ofZy1']//li"));
		for(WebElement sugg : allsugg)
		{
			System.out.println(sugg.getText());
			if(sugg.getText().contains("puma t shirt"))
			{
				Thread.sleep(2000);
				sugg.click();
			}
		}
	}

}
