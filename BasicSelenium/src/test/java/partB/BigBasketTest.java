package partB;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;


public class BigBasketTest{
	@Test
	public void bigbasket() throws Throwable {
		WebDriver d= new FirefoxDriver();
		d.get("https://www.bigbasket.com");
		d.manage().window().maximize();
		d.findElement(By.xpath("(//input[@placeholder='Search for Products...'])[2]")).sendKeys("paneer");
		Thread.sleep(3000);
		List<WebElement> ele = d.findElements(By.xpath("//span[@class=\"Label-sc-15v1nk5-0 QuickSearch___StyledLabel2-sc-rtz2vl-7 gJxZPQ gFDEBU\"]"));
		int count=0;
		for(WebElement i : ele)
		{
			System.out.println(i.getText());
			count++;
			if(i.getText().contains("Malai Paneer"))
			{
				i.click();
			}
			
		}
		System.out.println("Total autosuggestions "+count);
	}

}
