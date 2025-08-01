package partB;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Synchronisa {

	public static void main(String[] args) throws Throwable  {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Thread.sleep(30000);
		d.get("https://www.shoppersstack.com");
		
		WebElement loginBtn = d.findElement(By.xpath("//button[@id='loginBtn']"));
		loginBtn.click();

	}

}
