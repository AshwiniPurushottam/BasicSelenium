package partB;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Synchro {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		//implicit wait
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
		d.get("https://shoppersstack.com/products_page/25");
		WebElement pin = d.findElement(By.xpath("//input[@id='Check Delivery']"));
		pin.sendKeys("123467");
		WebElement check = d.findElement(By.xpath("//button[@id='Check']"));
		//explicit wait
		WebDriverWait wait = new WebDriverWait(d,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(check));
		check.click();
		

	}

}
