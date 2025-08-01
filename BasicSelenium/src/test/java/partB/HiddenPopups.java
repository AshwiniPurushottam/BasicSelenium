package partB;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenPopups {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.get("https://www.makemytrip.com/");
		WebElement clsbtn = d.findElement(By.xpath("//span[@class='commonModal__close']"));
		clsbtn.click();
		WebElement departure = d.findElement(By.xpath("//span[text()='Departure']"));
		departure.click();
		WebElement date = d.findElement(By.xpath("//div[@aria-label='Tue Aug 12 2025']"));
		date.click();
	}
	
}