package classpractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpath {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://www.amazon.in");
		d.manage().window().maximize();
		//relative path using attributename and attribute value, we use @
				//d.findElement(By.xpath("//input[@type='text']")).sendKeys("bluetooth");
				//d.findElement(By.xpath("//span[@id='nav-search-submit-text']")).click();
				//=========================================================================
				//relative xpath for visible text
				//d.findElement(By.xpath("//a[text()='Mobiles']")).click();
				//=========================================================
		/*d.findElement(By.xpath("//input[@placeholder='Search Amazon.in']")).sendKeys("Puma shoe");
		d.findElement(By.xpath("//span[@id='nav-search-submit-text']")).click();
		List<WebElement> shoe = d.findElements(By.xpath("//a[@class='a-link-normal s-line-clamp-2 s-line-clamp-3-for-col-12 s-link-style a-text-normal']"));
		for(WebElement e : shoe)
		{
			System.out.println("Puma shoe available"+e.getText());
		}*/
		//=====================================================================
		//Xpath contains attribute(removes space, special characters,numbers from path(optimize the path)
		//syntax - //htmltag@contains(@Attributename, ''Attributevalue)]
		//d.findElement(By.xpath("//input[contains(@id,'tw')]")).sendKeys("puma");
		//d.findElement(By.xpath("//input[contains(@type,'s')]")).click();
		//=========================================================================
		d.findElement(By.xpath("//a[contains(text(),'Mo')]")).click();
		
		
	}

}
