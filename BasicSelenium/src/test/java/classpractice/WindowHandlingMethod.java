package classpractice;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class WindowHandlingMethod {

	public static void main(String[] args) {
		
		WebDriver d = new ChromeDriver();
		d.get("https://www.flipkart.com");
		System.out.println(d.getTitle());
		d.findElement(By.name("q")).sendKeys("iphone"); 
		d.findElement(By.cssSelector("[type=\"submit\"]")).click();
		String win1 = d.getWindowHandle();
		System.out.println(win1);
		
		d.findElement(By.xpath("(//div[@class=\"KzDlHZ\"])[1]")).click();
		Set<String> allwin = d.getWindowHandles();
		System.out.println(allwin);
		d.close();
		d.quit();
		
	}

}
