package partB;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AmazonHandlingAutoSuggest {

	public static void main(String[] args) throws Throwable {
		WebDriver d = new FirefoxDriver();
		d.get("https://www.amazon.in");
		d.manage().window().maximize();
		d.findElement(By.xpath("//input[@type='text']")).sendKeys("puma");
		List<WebElement> ele = d.findElements(By.xpath("//div[@class='s-suggestion s-suggestion-ellipsis-direction']"));
		Thread.sleep(1000);
		for(WebElement e : ele)
		{
			System.out.println(e.getText());
		}
	}

}
